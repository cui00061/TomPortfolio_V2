<template>
  <div class="photo-divider">
    <img :src="src" :alt="alt" :style="{ objectPosition }" data-parallax />
    <div class="pd-overlay"></div>
  </div>
</template>

<script setup>
defineProps({
  src:            { type: String, required: true },
  alt:            { type: String, default: '' },
  objectPosition: { type: String, default: 'center 40%' },
})
</script>

<style scoped>
.photo-divider {
  width: 100%; height: 280px;
  overflow: hidden; position: relative;
}
.photo-divider img {
  width: 100%; height: 130%;
  object-fit: cover;
  filter: grayscale(30%) brightness(0.85);
  transition: filter .6s ease;
  will-change: transform;
}
.photo-divider:hover img { filter: grayscale(0%) brightness(1); }
.pd-overlay {
  position: absolute; inset: 0;
  background: linear-gradient(
    180deg,
    rgba(242,241,238,.4) 0%,
    transparent 30%,
    transparent 70%,
    rgba(242,241,238,.4) 100%
  );
  pointer-events: none;
}

@media (max-width: 900px) { .photo-divider { height: 200px; } }
@media (max-width: 520px)  { .photo-divider { height: 160px; } }
</style>
