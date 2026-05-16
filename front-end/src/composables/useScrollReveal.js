import { onMounted, onUnmounted } from 'vue'

export function useScrollReveal() {
  let observer

  function reobserve() {
    if (!observer) return
    document.querySelectorAll('.reveal, .reveal-left, .reveal-right')
      .forEach(el => observer.observe(el))
  }

  onMounted(() => {
    observer = new IntersectionObserver((entries) => {
      entries.forEach(e => { if (e.isIntersecting) e.target.classList.add('visible') })
    }, { threshold: 0.12, rootMargin: '0px 0px -50px 0px' })

    reobserve()
  })

  onUnmounted(() => observer?.disconnect())

  return { reobserve }
}
