<template>
  <section class="section section-pad" id="education">
    <div class="sec-label">Education</div>

    <div class="edu-card reveal">
      <div>
        <div class="edu-header">
          <div class="edu-crest">
            <img src="/images/uOttawa_logo.png" alt="University of Ottawa" />
          </div>
          <div class="edu-school">University of Ottawa</div>
        </div>
        <div class="edu-degree">
          Honours Bachelor of Science<br>
          Computer Science &nbsp;·&nbsp; 2023 – 2026
        </div>
        <div class="edu-gpa">
          <span class="num" data-count="8.1" data-decimals="1">0</span>
          <span class="of">/ 10 CGPA</span>
        </div>
      </div>

      <div>
        <div class="edu-courses-label">Relevant Coursework</div>
        <div class="edu-courses">
          <span
            v-for="(course, i) in courses"
            :key="course"
            :style="{ transitionDelay: `${0.1 + i * 0.05}s` }"
          >{{ course }}</span>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
const courses = [
  'Artificial Intelligence',
  'Data Science',
  'Information Retrieval',
  'Computer Networks',
  'Virtual Reality',
  'Algorithm Design',
  'Software Requirements',
]
</script>

<style scoped>
.edu-card {
  background: var(--bg-white); border: 1px solid var(--border-light);
  padding: 48px 44px; display: grid; grid-template-columns: 1fr 1fr; gap: 48px;
}
.edu-header { display: flex; align-items: center; gap: 18px; margin-bottom: 12px; }
.edu-crest {
  width: 72px; height: 72px; flex-shrink: 0; border-radius: 8px;
  display: flex; align-items: center; justify-content: center;
  overflow: hidden;
}
.edu-crest img { width: 100%; height: 100%; object-fit: contain; transform: scale(1.8); }
.edu-school {
  font-family: var(--font-display); font-weight: 800;
  font-size: 26px; letter-spacing: -.025em; line-height: 1.15;
}
.edu-degree { font-size: 15px; color: var(--text-muted); line-height: 1.6; margin-bottom: 20px; }
.edu-gpa { display: inline-flex; align-items: baseline; gap: 8px; font-family: var(--font-display); }
.edu-gpa .num { font-weight: 800; font-size: 36px; letter-spacing: -.02em; }
.edu-gpa .of  { font-size: 14px; color: var(--text-muted); }

.edu-courses-label {
  font-family: var(--font-display); font-size: 11px; font-weight: 600;
  letter-spacing: .1em; text-transform: uppercase; color: var(--text-light);
  margin-bottom: 14px;
}
.edu-courses-label::before {
  content: '→ ';
  font-family: var(--font-body); font-weight: 400; letter-spacing: 0;
}
.edu-courses { display: flex; flex-wrap: wrap; gap: 8px; }
.edu-courses span {
  font-size: 12.5px; font-weight: 400; padding: 6px 14px;
  border: 1px solid var(--border); border-radius: 100px; color: var(--text-muted);
  opacity: 0; transform: translateY(8px);
  transition: opacity .4s ease, transform .4s ease;
}

@media (max-width: 900px) {
  .edu-card { grid-template-columns: 1fr; gap: 32px; }
}
</style>
