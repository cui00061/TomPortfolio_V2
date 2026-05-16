<template>
  <footer>
    <div class="f-copy">/* &copy; 2026 Tom Cui */</div>
    <div class="f-links">
      <a href="https://www.linkedin.com/in/tom-cui-3a5028329/" target="_blank">LinkedIn</a>
      <a href="https://github.com/cui00061" target="_blank">GitHub</a>
      <a href="https://tomcui.com/" target="_blank">Website</a>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped>
footer {
  max-width: var(--max-w); margin: 0 auto; padding: 36px var(--px);
  border-top: 1px solid var(--border);
  display: flex; justify-content: space-between; align-items: center;
}
.f-copy { font-size: 13px; color: var(--text-light); font-family: var(--font-mono); letter-spacing: .02em; }
.f-links { display: flex; gap: 24px; }
.f-links a {
  font-size: 13px; color: var(--text-muted); text-decoration: none; transition: color .3s;
}
.f-links a:hover { color: var(--text); }

@media (max-width: 900px) {
  footer { flex-direction: column; gap: 14px; }
}
</style>
