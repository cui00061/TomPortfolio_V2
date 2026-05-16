import { onMounted, onUnmounted } from 'vue'

export function useActiveNav() {
  let ticking = false

  function update() {
    const sections = document.querySelectorAll('section[id]')
    const navLinks = document.querySelectorAll('.nav-links a')

    // The section whose top edge is closest to (but still above) this line is "active"
    const triggerLine = 140

    let activeId = null
    sections.forEach(section => {
      if (section.getBoundingClientRect().top <= triggerLine) {
        activeId = section.id
      }
    })

    navLinks.forEach(a => {
      a.classList.toggle('active', a.getAttribute('href') === `#${activeId}`)
    })
  }

  function onScroll() {
    if (ticking) return
    ticking = true
    requestAnimationFrame(() => {
      update()
      ticking = false
    })
  }

  onMounted(() => {
    window.addEventListener('scroll', onScroll, { passive: true })
    update()
  })

  onUnmounted(() => window.removeEventListener('scroll', onScroll))
}
