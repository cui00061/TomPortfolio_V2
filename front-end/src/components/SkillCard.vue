<template>
  <div :class="['skill-card reveal', { featured }]" :style="{ '--i': index }">
    <div>
      <div class="sc-label">{{ label }}</div>
      <div class="sc-title">{{ title }}</div>
      <div v-if="desc" class="sc-desc">{{ desc }}</div>
      <div class="sc-list">
        <span
          v-for="(tag, i) in tags"
          :key="tag"
          :style="{ transitionDelay: `${0.1 + i * 0.05}s` }"
        >{{ tag }}</span>
      </div>
    </div>
    <div v-if="featured && stats" class="ai-highlight">
      <div v-for="stat in stats" :key="stat.num" class="ai-stat">
        <div
          class="num"
          :data-count="stat.num"
          :data-suffix="stat.suffix || ''"
          :data-decimals="stat.decimals || 0"
        >0</div>
        <div class="label" v-html="stat.label"></div>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps({
  index:    { type: Number,  default: 0 },
  featured: { type: Boolean, default: false },
  label:    { type: String,  required: true },
  title:    { type: String,  required: true },
  desc:     { type: String,  default: '' },
  tags:     { type: Array,   default: () => [] },
  stats:    { type: Array,   default: null },
})
</script>

<style scoped>
.skill-card {
  background: var(--bg-white); padding: 36px 32px;
  border: 1px solid var(--border-light);
  transition: transform .3s ease, box-shadow .3s ease;
}
.skill-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 32px rgba(0,0,0,.06);
}
.skill-card.featured {
  grid-column: 1 / -1;
  background: var(--text); color: #fff;
  display: grid; grid-template-columns: 1fr 1.2fr; gap: 48px;
  align-items: center; padding: 48px 44px;
}
.skill-card.featured .sc-label { color: rgba(255,255,255,.5); }
.skill-card.featured .sc-title { color: #fff; }
.skill-card.featured .sc-desc  { color: rgba(255,255,255,.6); }
.skill-card.featured .sc-list span {
  background: rgba(255,255,255,.1);
  color: rgba(255,255,255,.85);
  border-color: rgba(255,255,255,.15);
}

.sc-label {
  font-family: var(--font-display); font-size: 11px; font-weight: 600;
  letter-spacing: .1em; text-transform: uppercase; color: var(--text-light);
  margin-bottom: 14px;
}
.sc-label::before {
  content: '→ ';
  font-family: var(--font-body); font-weight: 400; letter-spacing: 0;
}
.sc-title {
  font-family: var(--font-display); font-weight: 700;
  font-size: 22px; letter-spacing: -.02em; margin-bottom: 18px;
}
.sc-desc {
  font-size: 14.5px; line-height: 1.65; color: var(--text-muted); margin-bottom: 20px;
}
.sc-list { display: flex; flex-wrap: wrap; gap: 8px; }
.sc-list span {
  font-size: 12.5px; font-weight: 500; letter-spacing: .02em;
  padding: 6px 14px; border: 1px solid var(--border);
  border-radius: 100px; color: var(--text-muted);
  opacity: 0; transform: translateY(8px);
  transition: opacity .4s ease, transform .4s ease;
}

.ai-highlight { display: flex; flex-direction: column; gap: 20px; }
.ai-stat { display: flex; align-items: baseline; gap: 12px; }
.ai-stat .num {
  font-family: var(--font-display); font-weight: 800;
  font-size: 42px; letter-spacing: -.03em; color: #fff;
}
.ai-stat .label { font-size: 14px; color: rgba(255,255,255,.55); line-height: 1.5; }

@media (max-width: 900px) {
  .skill-card.featured { grid-template-columns: 1fr; gap: 28px; }
}
</style>
