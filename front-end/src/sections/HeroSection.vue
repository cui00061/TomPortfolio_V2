<template>
  <section class="hero">
    <div class="hero-title-row">
      <h1>
        <span class="line">Full-Stack Developer</span>
        <span class="line">&amp; AI Enthusiast</span>
      </h1>
      <div class="hero-avatar">
        <img src="/images/Tom.jpg" alt="Tom Cui" style="object-position: 65% 15%;" />
      </div>
    </div>

    <p class="hero-sub">
      <span id="typing-target">Computer Science graduate who builds end-to-end applications from zero to production. I leverage AI-assisted development to accelerate workflows and deliver polished, thoughtful solutions.</span><span id="typing-cursor" class="typing-cursor"></span>
    </p>

    <div class="hero-meta">
      <a href="https://www.linkedin.com/in/tom-cui-3a5028329/" target="_blank">
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M16 8a6 6 0 016 6v7h-4v-7a2 2 0 00-4 0v7h-4v-7a6 6 0 016-6z"/>
          <rect x="2" y="9" width="4" height="12"/>
          <circle cx="4" cy="4" r="2"/>
        </svg>
        LinkedIn
      </a>
      <a href="mailto:tomthui0000@gmail.com">
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <rect x="2" y="4" width="20" height="16" rx="2"/>
          <path d="M22 7l-8.97 5.7a1.94 1.94 0 01-2.06 0L2 7"/>
        </svg>
        tomthui0000@gmail.com
      </a>
      <a href="https://tomcui.com/" target="_blank">
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <circle cx="12" cy="12" r="10"/>
          <path d="M2 12h20M12 2a15.3 15.3 0 014 10 15.3 15.3 0 01-4 10 15.3 15.3 0 01-4-10 15.3 15.3 0 014-10z"/>
        </svg>
        tomcui.com
      </a>
    </div>
  </section>
</template>

<script setup>
import { useTypingEffect } from '../composables/useTypingEffect.js'
useTypingEffect('typing-target', 'typing-cursor')
</script>

<style scoped>
.hero {
  min-height: 82vh; display: flex; flex-direction: column; justify-content: center;
  padding: 160px var(--px) 80px;
  max-width: var(--max-w); margin: 0 auto;
}
.hero-title-row {
  display: flex; align-items: center; justify-content: space-between;
}
.hero-avatar {
  width: 180px; height: 180px; border-radius: 50%; flex-shrink: 0;
  overflow: hidden; border: 2px solid var(--border);
  opacity: 0; animation: fadeIn .8s ease .08s forwards;
}
.hero-avatar img {
  width: 100%; height: 100%; object-fit: cover;
  filter: grayscale(20%);
  transition: filter .4s ease;
}
.hero-avatar:hover img { filter: grayscale(0%); }

h1 {
  font-family: var(--font-display); font-weight: 800;
  font-size: clamp(46px, 7.2vw, 104px); line-height: 1.03;
  letter-spacing: -0.035em; max-width: 1100px;
}
.line {
  display: block; opacity: 0; transform: translateY(36px);
  animation: slideUp .85s cubic-bezier(.16,1,.3,1) forwards;
}
.line:nth-child(1) { animation-delay: .12s; }
.line:nth-child(2) { animation-delay: .24s; }

.hero-sub {
  margin-top: 40px; font-size: 17px; color: var(--text-muted);
  max-width: 520px; line-height: 1.7;
}
#typing-target { opacity: 0; }

.hero-meta {
  margin-top: 32px; display: flex; gap: 28px; flex-wrap: wrap;
  opacity: 0; animation: fadeIn .9s ease 2.8s forwards;
}
.hero-meta a {
  font-size: 13px; color: var(--text-muted);
  text-decoration: none; display: flex; align-items: center; gap: 6px;
}
.hero-meta a:hover { color: var(--text); }
.hero-meta svg { width: 14px; height: 14px; flex-shrink: 0; }

@media (max-width: 900px) {
  .hero { min-height: auto; padding-top: 130px; padding-bottom: 60px; }
  .hero-avatar { width: 130px; height: 130px; }
  .hero-title-row { gap: 18px; }
}
@media (max-width: 520px) {
  h1 { font-size: 36px; }
  .hero-avatar { width: 88px; height: 88px; }
  .hero-title-row { gap: 14px; }
}
</style>
