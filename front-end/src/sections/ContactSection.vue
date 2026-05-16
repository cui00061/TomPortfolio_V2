<template>
  <section class="section contact" id="contact">
    <h2 class="contact-heading reveal-left">Have a project<br>or opportunity?</h2>
    <div class="contact-right reveal-right">
      <p class="contact-text">
        I'm always open to new opportunities, collaborations, or just a conversation
        about tech and design. Feel free to reach out through any channel below.
      </p>
      <div class="contact-links">
        <a class="contact-link" href="mailto:tomthui0000@gmail.com">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <rect x="2" y="4" width="20" height="16" rx="2"/>
            <path d="M22 7l-8.97 5.7a1.94 1.94 0 01-2.06 0L2 7"/>
          </svg>
          tomthui0000@gmail.com
        </a>
        <a class="contact-link" href="tel:+16133551119">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M22 16.92v3a2 2 0 01-2.18 2 19.79 19.79 0 01-8.63-3.07 19.5 19.5 0 01-6-6 19.79 19.79 0 01-3.07-8.67A2 2 0 014.11 2h3a2 2 0 012 1.72c.127.96.361 1.903.7 2.81a2 2 0 01-.45 2.11L8.09 9.91a16 16 0 006 6l1.27-1.27a2 2 0 012.11-.45c.907.339 1.85.573 2.81.7A2 2 0 0122 16.92z"/>
          </svg>
          613-355-1119
        </a>
        <a class="contact-link" href="https://www.linkedin.com/in/tom-cui-3a5028329/" target="_blank">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M16 8a6 6 0 016 6v7h-4v-7a2 2 0 00-4 0v7h-4v-7a6 6 0 016-6z"/>
            <rect x="2" y="9" width="4" height="12"/>
            <circle cx="4" cy="4" r="2"/>
          </svg>
          LinkedIn Profile
        </a>
      </div>
      <div class="lang-badges">
        <span class="lang-badge">English</span>
        <span class="lang-badge">Mandarin 中文</span>
      </div>
    </div>
  </section>
</template>

<script setup>
</script>

<style scoped>
.contact {
  display: grid; grid-template-columns: 1fr 1fr; gap: 80px;
  padding-top: 100px; padding-bottom: 100px;
  border-top: 1px solid var(--border);
}
.contact-heading {
  font-family: var(--font-display); font-weight: 800;
  font-size: clamp(36px, 4.5vw, 64px); letter-spacing: -.035em; line-height: 1.08;
}
.contact-right { align-self: center; }
.contact-text {
  font-size: 16px; line-height: 1.7; color: var(--text-muted); margin-bottom: 32px;
}
.contact-links { display: flex; flex-direction: column; gap: 16px; }
.contact-link {
  display: flex; align-items: center; gap: 12px;
  font-size: 15px; color: var(--text); text-decoration: none;
  font-weight: 500; transition: gap .3s ease;
}
.contact-link:hover { gap: 16px; }
.contact-link svg { width: 20px; height: 20px; flex-shrink: 0; color: var(--text-muted); }
.lang-badges { display: flex; gap: 10px; margin-top: 28px; }
.lang-badge {
  font-size: 12.5px; font-weight: 500; letter-spacing: .04em;
  padding: 7px 16px; border: 1px solid var(--border); border-radius: 100px;
  color: var(--text-muted);
}

@media (max-width: 900px) {
  .contact { grid-template-columns: 1fr; gap: 40px; }
}
</style>
