<template>
  <div class="divider-wrap">
    <div class="section divider-inner">
      <span class="divider-line"></span>
      <span class="divider-symbol">{{ symbol }}</span>
      <span class="divider-line"></span>
    </div>
  </div>
</template>

<script setup>
defineProps({
  symbol: { type: String, default: '//' },
})
</script>

<style scoped>
.divider-wrap {
  padding: 40px 0;
}
.divider-inner {
  display: flex;
  align-items: center;
  gap: 20px;
  max-width: var(--max-w);
  margin: 0 auto;
  padding: 0 var(--px);
}
.divider-line {
  flex: 1;
  height: 1px;
  background: var(--border);
}
.divider-symbol {
  font-family: var(--font-mono);
  font-size: 12px;
  color: var(--text-light);
  letter-spacing: 0.06em;
  flex-shrink: 0;
  user-select: none;
}
</style>
