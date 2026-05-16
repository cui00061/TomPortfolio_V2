<template>
  <section class="section section-pad" id="gallery">
    <div class="sec-label">Beyond the Code</div>
    <p class="gallery-intro">
      Outside of coding, I'm usually either working out or taking photos. Photography has been
      part of my life since I was 15, inspired by my grandfather, who taught me to record the
      places I go and the moments I want to remember. Sometimes I take my camera outside;
      sometimes I capture worlds inside games.
    </p>

    <!-- Grid: 8 photos, seat replaces wave -->
    <div class="gallery-grid reveal">
      <div
        v-for="(item, i) in gridPhotos"
        :key="item.src"
        class="g-item"
        @click="openAt(i)"
      >
        <img :src="item.src" :alt="item.alt" />
      </div>
    </div>

    <!-- More button -->
    <div class="gallery-more">
      <button class="more-btn" @click="openAt(gridPhotos.length)">
        // more <span class="more-arrow">-&gt;</span>
      </button>
    </div>
  </section>

  <!-- Lightbox -->
  <Teleport to="body">
    <Transition name="lb-fade">
      <div v-if="lb.open" class="lb-overlay" @click.self="close">
        <div class="lb-window">

          <!-- Header -->
          <div class="lb-header">
            <span class="lb-index">{{ pad(lb.index + 1) }} / {{ pad(allPhotos.length) }}</span>
            <button class="lb-close" @click="close" aria-label="Close">×</button>
          </div>

          <!-- Image (no crop, full image shown) -->
          <div class="lb-img-wrap">
            <Transition :name="lb.dir === 1 ? 'lb-slide-left' : 'lb-slide-right'" mode="out-in">
              <img
                :key="lb.index"
                :src="allPhotos[lb.index].src"
                :alt="allPhotos[lb.index].alt"
              />
            </Transition>
          </div>

          <!-- Nav (no caption) -->
          <div class="lb-footer">
            <button class="lb-nav" @click="prev">
              <span class="lb-arrow">&lt;-</span> prev
            </button>
            <button class="lb-nav" @click="next">
              next <span class="lb-arrow">-&gt;</span>
            </button>
          </div>

          <!-- Thumbnail strip -->
          <div class="lb-thumbs" ref="thumbsRef">
            <div
              v-for="(item, i) in allPhotos"
              :key="item.src"
              :class="['lb-thumb', { active: i === lb.index }]"
              @click="jumpTo(i)"
            >
              <img :src="item.src" :alt="item.alt" />
            </div>
          </div>

        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script setup>
import { reactive, ref, watch, nextTick, onMounted, onUnmounted } from 'vue'

// Photos shown in the grid (seat replaces wave)
const gridPhotos = [
  { src: '/images/photo-lighthouse.jpg',      alt: 'Lighthouse' },
  { src: '/images/photo-cliff-waves.jpg',     alt: 'Cliff & Waves' },
  { src: '/images/seat.jpg',                  alt: 'Seat' },
  { src: '/images/photo-stickers.jpg',        alt: 'Street Art' },
  { src: '/images/photo-leaves.jpg',          alt: 'Hosta Leaves' },
  { src: '/images/photo-rocky-landscape.jpg', alt: 'Rocky Landscape' },
  { src: '/images/photo-moss-rocks.jpg',      alt: 'Moss & Rocks' },
  { src: '/images/photo-buildings.jpg',       alt: 'Glass Buildings' },
]

// All photos in the lightbox (grid + extras hidden behind "more")
const allPhotos = [
  ...gridPhotos,
  { src: '/images/photo-wave.jpg',  alt: 'Wave' },
  { src: '/images/city.jpg',        alt: 'City' },
  { src: '/images/climb.jpg',       alt: 'Climb' },
  { src: '/images/cola.jpg',        alt: 'Cola' },
  { src: '/images/fu.jpg',          alt: 'Fu' },
  { src: '/images/magpie.jpg',      alt: 'Magpie' },
  { src: '/images/season.jpg',      alt: 'Season' },
  { src: '/images/sparrow.jpg',     alt: 'Sparrow' },
  { src: '/images/tiantan.jpg',     alt: 'Tiantan' },
  { src: '/images/DS1.jpg',         alt: 'DS1' },
  { src: '/images/DS2.jpg',         alt: 'DS2' },
  { src: '/images/DS3.png',         alt: 'DS3' },
  { src: '/images/DS4.jpg',         alt: 'DS4' },
  { src: '/images/DS5.jpg',         alt: 'DS5' },
  { src: '/images/DS6.jpg',         alt: 'DS6' },
]

const lb = reactive({ open: false, index: 0, dir: 1 })
const thumbsRef = ref(null)

function pad(n) { return String(n).padStart(2, '0') }

function openAt(i) {
  lb.index = i
  lb.dir = 1
  lb.open = true
  document.body.style.overflow = 'hidden'
}

function close() {
  lb.open = false
  document.body.style.overflow = ''
}

function prev() {
  lb.dir = -1
  lb.index = (lb.index - 1 + allPhotos.length) % allPhotos.length
}

function next() {
  lb.dir = 1
  lb.index = (lb.index + 1) % allPhotos.length
}

function jumpTo(i) {
  lb.dir = i > lb.index ? 1 : -1
  lb.index = i
}

// Keep active thumbnail in view
watch(() => lb.index, (i) => {
  nextTick(() => {
    if (!thumbsRef.value) return
    const thumb = thumbsRef.value.children[i]
    if (thumb) thumb.scrollIntoView({ behavior: 'smooth', block: 'nearest', inline: 'center' })
  })
})

function onKey(e) {
  if (!lb.open) return
  if (e.key === 'ArrowRight') next()
  if (e.key === 'ArrowLeft')  prev()
  if (e.key === 'Escape')     close()
}

onMounted(()  => window.addEventListener('keydown', onKey))
onUnmounted(() => window.removeEventListener('keydown', onKey))
</script>

<style scoped>
/* ── Gallery grid ── */
.gallery-intro {
  font-size: 16px; line-height: 1.7; color: var(--text-muted);
  max-width: 520px; margin-bottom: 48px;
}
.gallery-grid {
  display: grid; grid-template-columns: repeat(4, 1fr);
  grid-template-rows: auto; gap: 10px;
}
.g-item {
  overflow: hidden; background: #e0dfdc;
  position: relative; cursor: pointer;
}
.g-item:nth-child(1) { grid-column: span 2; grid-row: span 2; }
.g-item:nth-child(6) { grid-column: span 2; }

.g-item img {
  width: 100%; height: 100%; object-fit: cover; aspect-ratio: 1;
  transition: transform .5s cubic-bezier(.16,1,.3,1), filter .4s ease;
  filter: grayscale(12%);
  display: block;
}
.g-item:nth-child(1) img { aspect-ratio: 1; }
.g-item:nth-child(6) img { aspect-ratio: 2/1; }
.g-item:hover img { transform: scale(1.05); filter: grayscale(0%); }

/* ── More button ── */
.gallery-more {
  margin-top: 24px; display: flex; justify-content: flex-end;
}
.more-btn {
  font-family: var(--font-mono); font-size: 13px; font-weight: 500;
  letter-spacing: .04em; color: var(--text-muted);
  background: none; border: none; cursor: pointer;
  display: inline-flex; align-items: center; gap: 6px;
  transition: color .25s;
  padding: 0;
}
.more-btn:hover { color: var(--text); }
.more-btn:hover .more-arrow { transform: translateX(4px); }
.more-arrow {
  font-family: var(--font-mono);
  display: inline-block; transition: transform .3s ease;
}

/* ── Lightbox overlay ── */
.lb-overlay {
  position: fixed; inset: 0; z-index: 200;
  background: rgba(10, 10, 10, 0.75);
  backdrop-filter: blur(6px);
  -webkit-backdrop-filter: blur(6px);
  display: flex; align-items: center; justify-content: center;
  padding: 20px;
}

/* ── Lightbox window ── */
.lb-window {
  background: var(--bg);
  border: 1px solid var(--border);
  width: 100%; max-width: 800px;
  max-height: 92vh;
  display: flex; flex-direction: column;
  overflow: hidden;
}

/* Header */
.lb-header {
  display: flex; justify-content: space-between; align-items: center;
  padding: 12px 18px;
  border-bottom: 1px solid var(--border-light);
  flex-shrink: 0;
}
.lb-index {
  font-family: var(--font-mono); font-size: 12px;
  color: var(--text-muted); letter-spacing: .06em;
}
.lb-close {
  font-family: var(--font-mono); font-size: 20px; line-height: 1;
  color: var(--text-muted); background: none; border: none;
  cursor: pointer; padding: 0 2px;
  transition: color .2s;
}
.lb-close:hover { color: var(--text); }

/* Image area — full image, no crop */
.lb-img-wrap {
  flex: 1; min-height: 0;
  background: #111;
  display: flex; align-items: center; justify-content: center;
  overflow: hidden;
  position: relative;
}
.lb-img-wrap img {
  max-width: 100%;
  max-height: 100%;
  width: auto; height: auto;
  object-fit: contain;
  display: block;
}

/* Nav (no caption) */
.lb-footer {
  display: flex; align-items: center; justify-content: space-between;
  padding: 12px 18px;
  border-top: 1px solid var(--border-light);
  flex-shrink: 0;
}
.lb-nav {
  font-family: var(--font-display); font-size: 13px; font-weight: 600;
  letter-spacing: .02em; color: var(--text-muted);
  background: none; border: none; cursor: pointer;
  display: flex; align-items: center; gap: 6px;
  transition: color .2s;
}
.lb-nav:hover { color: var(--text); }
.lb-arrow { font-family: var(--font-mono); }

/* Thumbnail strip */
.lb-thumbs {
  display: flex; gap: 5px;
  padding: 10px 18px;
  overflow-x: auto;
  border-top: 1px solid var(--border-light);
  flex-shrink: 0;
  scrollbar-width: thin;
  scrollbar-color: var(--border) transparent;
}
.lb-thumbs::-webkit-scrollbar { height: 4px; }
.lb-thumbs::-webkit-scrollbar-track { background: transparent; }
.lb-thumbs::-webkit-scrollbar-thumb { background: var(--border); border-radius: 2px; }

.lb-thumb {
  width: 54px; height: 40px; flex-shrink: 0;
  cursor: pointer; overflow: hidden;
  border: 1.5px solid transparent;
  opacity: 0.45;
  transition: opacity .2s, border-color .2s;
}
.lb-thumb.active {
  opacity: 1;
  border-color: var(--text);
}
.lb-thumb:hover { opacity: 0.8; }
.lb-thumb img {
  width: 100%; height: 100%;
  object-fit: cover; display: block;
}

/* ── Overlay open/close transition ── */
.lb-fade-enter-active,
.lb-fade-leave-active { transition: opacity .22s ease; }
.lb-fade-enter-from,
.lb-fade-leave-to { opacity: 0; }

.lb-fade-enter-active .lb-window,
.lb-fade-leave-active .lb-window {
  transition: transform .22s cubic-bezier(.16,1,.3,1), opacity .22s ease;
}
.lb-fade-enter-from .lb-window { transform: translateY(14px); opacity: 0; }
.lb-fade-leave-to .lb-window   { transform: translateY(6px);  opacity: 0; }

/* ── Photo slide transition ── */
.lb-slide-left-enter-active,
.lb-slide-left-leave-active,
.lb-slide-right-enter-active,
.lb-slide-right-leave-active {
  transition: opacity .18s ease, transform .18s cubic-bezier(.16,1,.3,1);
  position: absolute;
}
.lb-slide-left-enter-from  { opacity: 0; transform: translateX(20px); }
.lb-slide-left-leave-to    { opacity: 0; transform: translateX(-20px); }
.lb-slide-right-enter-from { opacity: 0; transform: translateX(-20px); }
.lb-slide-right-leave-to   { opacity: 0; transform: translateX(20px); }

/* ── Responsive ── */
@media (max-width: 900px) {
  .gallery-grid { grid-template-columns: repeat(2, 1fr); }
  .g-item:nth-child(1) { grid-column: span 2; grid-row: span 1; }
  .g-item:nth-child(1) img { aspect-ratio: 2/1; }
  .g-item:nth-child(6) { grid-column: span 2; }
  .lb-thumb { width: 44px; height: 33px; }
}
@media (max-width: 520px) {
  .lb-overlay { padding: 0; }
  .lb-window  { max-height: 100vh; border: none; }
}
</style>
