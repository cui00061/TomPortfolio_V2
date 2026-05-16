import { onMounted } from 'vue'

export function useCountAnimation() {
  onMounted(() => {
    const observer = new IntersectionObserver((entries) => {
      entries.forEach(e => {
        if (!e.isIntersecting || e.target.dataset.counted) return
        e.target.dataset.counted = 'true'
        const target   = parseFloat(e.target.dataset.count)
        const suffix   = e.target.dataset.suffix || ''
        const decimals = parseInt(e.target.dataset.decimals) || 0
        const duration = 1200
        const start    = performance.now()

        function update(now) {
          const progress = Math.min((now - start) / duration, 1)
          const eased    = 1 - Math.pow(1 - progress, 3)
          e.target.textContent = (target * eased).toFixed(decimals) + suffix
          if (progress < 1) requestAnimationFrame(update)
        }
        requestAnimationFrame(update)
      })
    }, { threshold: 0.5 })

    document.querySelectorAll('[data-count]').forEach(c => observer.observe(c))
  })
}
