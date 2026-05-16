<template>
  <article :class="['case reveal', { reverse }]">
    <div class="case-info">
      <div class="case-label">Project {{ num }}</div>
      <h2 class="case-title" v-html="title"></h2>
      <p class="case-desc">{{ desc }}</p>
      <div class="case-tags">
        <span
          v-for="(tag, i) in tags"
          :key="tag"
          class="case-tag"
          :style="{ transitionDelay: `${0.15 + i * 0.05}s` }"
        >{{ tag }}</span>
      </div>
      <button class="cta-btn" @click="emit('openDetail')">
        {{ linkText }}
      </button>
    </div>
    <div
      class="case-image"
      @mouseenter="pauseSlide"
      @mouseleave="resumeSlide"
    >
      <template v-if="imageUrls && imageUrls.length">
        <transition name="fade" mode="out-in">
          <img
            :key="currentIndex"
            :src="imageUrls[currentIndex]"
            :alt="`${title} screenshot ${currentIndex + 1}`"
            class="case-img"
          />
        </transition>
        <div v-if="imageUrls.length > 1" class="slide-dots">
          <button
            v-for="(_, i) in imageUrls"
            :key="i"
            :class="['dot', { active: i === currentIndex }]"
            @click.stop="currentIndex = i"
          />
        </div>
      </template>
      <div v-else class="case-image-inner">
        <slot name="icon">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
            <rect x="2" y="3" width="20" height="14" rx="2" ry="2"/>
            <line x1="8" y1="21" x2="16" y2="21"/>
            <line x1="12" y1="17" x2="12" y2="21"/>
          </svg>
        </slot>
        <span>Project Screenshot</span>
      </div>
    </div>
  </article>
</template>

<script setup>
import { ref, onMounted, onUnmounted, watch } from 'vue'

const props = defineProps({
  num:            { type: String,  required: true },
  title:          { type: String,  required: true },
  desc:           { type: String,  required: true },
  tags:           { type: Array,   default: () => [] },
  link:           { type: String,  default: '#' },
  linkText:       { type: String,  default: 'View Project' },
  external:       { type: Boolean, default: false },
  reverse:        { type: Boolean, default: false },
  imageUrls:      { type: Array,   default: () => [] },
  overview:       { type: String,  default: '' },
  whatBuilt:      { type: String,  default: '' },
  whatLearned:    { type: String,  default: '' },
  techDetails:    { type: String,  default: '' },
  additionalInfo: { type: String,  default: '' },
})

const emit = defineEmits(['openDetail'])

const currentIndex = ref(0)
let timer = null

function startSlide() {
  if (props.imageUrls.length <= 1) return
  timer = setInterval(() => {
    currentIndex.value = (currentIndex.value + 1) % props.imageUrls.length
  }, 4000)
}

function pauseSlide()  { clearInterval(timer) }
function resumeSlide() { startSlide() }

watch(() => props.imageUrls, () => { currentIndex.value = 0; pauseSlide(); startSlide() })

onMounted(startSlide)
onUnmounted(() => clearInterval(timer))
</script>

<style scoped>
.case {
  display: grid; grid-template-columns: 1fr 1.15fr; gap: 48px;
  padding: 72px 0; border-bottom: 1px solid var(--border);
}
.case:last-child { border-bottom: none; }

/* Flip layout for even projects */
.case.reverse {
  grid-template-columns: 1.15fr 1fr;
  direction: rtl;
}
.case.reverse > * { direction: ltr; }

.case-info { display: flex; flex-direction: column; justify-content: center; }
.case-label {
  font-family: var(--font-display); font-size: 12px; font-weight: 600;
  letter-spacing: .1em; text-transform: uppercase; color: var(--text-muted);
  margin-bottom: 28px; display: flex; align-items: center; gap: 10px;
}
.case-label::before {
  content: '>';
  font-family: var(--font-mono); font-weight: 400; font-size: 14px;
  color: var(--text-light);
}
.case-title {
  font-family: var(--font-display); font-weight: 800;
  font-size: clamp(28px, 3.5vw, 48px); letter-spacing: -.03em;
  line-height: 1.1; margin-bottom: 20px;
}
.case-desc {
  font-size: 15.5px; line-height: 1.7; color: var(--text-muted); max-width: 420px;
}
.case-tags { display: flex; gap: 8px; margin-top: 24px; flex-wrap: wrap; }
.case-tag {
  font-size: 12px; font-weight: 500; letter-spacing: .04em;
  padding: 6px 14px; border: 1px solid var(--border); border-radius: 100px;
  color: var(--text-muted);
  opacity: 0; transform: translateY(8px);
  transition: opacity .35s ease, transform .35s ease;
}
.case-image {
  width: 100%; aspect-ratio: 4/3; overflow: hidden; background: #111;
  display: flex; align-items: center; justify-content: center;
  position: relative;
}
.case-img {
  width: 100%; height: 100%; object-fit: contain; display: block;
}

.slide-dots {
  position: absolute; bottom: 10px; left: 50%; transform: translateX(-50%);
  display: flex; gap: 6px;
}
.dot {
  width: 6px; height: 6px; border-radius: 50%;
  background: rgba(255,255,255,0.3); border: none; cursor: pointer; padding: 0;
  transition: background 0.3s;
}
.dot.active { background: rgba(255,255,255,0.9); }

.fade-enter-active, .fade-leave-active { transition: opacity 0.5s ease; }
.fade-enter-from, .fade-leave-to       { opacity: 0; }
.case-image-inner {
  display: flex; flex-direction: column;
  align-items: center; justify-content: center; gap: 12px;
  width: 100%; height: 100%;
  font-family: var(--font-display); color: var(--text-light);
}
.case-image-inner :deep(svg) { width: 48px; height: 48px; opacity: .35; }
.case-image-inner span { font-size: 13px; font-weight: 500; letter-spacing: .04em; opacity: .5; }

.cta-btn {
  display: inline-flex; align-items: center; gap: 8px;
  margin-top: 28px; font-family: var(--font-display); font-weight: 600;
  font-size: 14px; letter-spacing: .02em; color: var(--text);
  text-decoration: none; background: none; border: none; cursor: pointer;
}
.cta-btn::after {
  content: '->';
  font-family: var(--font-mono); transition: transform .3s ease;
}
.cta-btn:hover::after { transform: translateX(5px); }

@media (max-width: 900px) {
  .case,
  .case.reverse { grid-template-columns: 1fr; direction: ltr; gap: 28px; }
  .case-image { order: -1; }
}
</style>
