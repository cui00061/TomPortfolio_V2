import { onMounted } from 'vue'

export function useTypingEffect(targetId, cursorId, delay = 800, speed = 18) {
  onMounted(() => {
    const target = document.getElementById(targetId)
    const cursor = document.getElementById(cursorId)
    if (!target) return

    const fullText = target.textContent.trim()
    target.textContent = ''
    target.style.opacity = '1'
    let i = 0

    setTimeout(() => {
      const interval = setInterval(() => {
        target.textContent = fullText.slice(0, ++i)
        if (i >= fullText.length) {
          clearInterval(interval)
          setTimeout(() => { if (cursor) cursor.style.display = 'none' }, 2000)
        }
      }, speed)
    }, delay)
  })
}
