<template>
  <nav>
    <div class="nav-name">&lt;Tom Cui /&gt;<span class="cursor"></span></div>
    <div class="nav-links">
      <a href="#skills">/ Skills</a>
      <a href="#projects">/ Projects</a>
      <a href="#education">/ Education</a>
      <a href="#gallery">/ Gallery</a>
      <a href="#contact">/ Contact</a>
    </div>
  </nav>
</template>

<script setup>
</script>

<style scoped>
nav {
  position: fixed; top: 0; left: 0; right: 0; z-index: 100;
  display: flex; justify-content: space-between; align-items: center;
  padding: 20px var(--px);
  background: rgba(242, 241, 238, 0.88);
  backdrop-filter: blur(16px);
  -webkit-backdrop-filter: blur(16px);
  border-bottom: 1px solid var(--border);
  animation: fadeDown .7s ease both;
}
.nav-name {
  font-family: var(--font-display); font-weight: 700;
  font-size: 13px; letter-spacing: .09em; text-transform: uppercase;
}
.nav-links { display: flex; gap: 28px; align-items: center; }
.nav-links a {
  font-size: 13px; font-weight: 500; color: var(--text);
  text-decoration: none; letter-spacing: .015em;
  position: relative; transition: color .3s;
}
.nav-links a::after {
  content: ''; position: absolute; bottom: -3px; left: 0;
  width: 0; height: 1.5px; background: var(--text);
  transition: width .35s cubic-bezier(.25,.1,.25,1);
}
.nav-links a:hover::after,
.nav-links a.active::after { width: 100%; }

@media (max-width: 900px) {
  nav { padding: 16px var(--px); }
  .nav-links { gap: 16px; }
  .nav-links a { font-size: 12px; }
}
</style>
