<template>
  <NavBar />
  <main>
    <HeroSection />
    <SectionDivider symbol="{ }" />
    <SkillsSection />
    <SectionDivider symbol="</>" />
    <ProjectsSection />
    <SectionDivider symbol="[ ]" />
    <EducationSection />
    <SectionDivider symbol="( )" />
    <GallerySection />
    <ContactSection />
  </main>
  <FooterBar />
</template>

<script setup>
import NavBar          from '../components/NavBar.vue'
import SectionDivider  from '../components/SectionDivider.vue'
import HeroSection     from '../sections/HeroSection.vue'
import SkillsSection   from '../sections/SkillsSection.vue'
import ProjectsSection from '../sections/ProjectsSection.vue'
import EducationSection from '../sections/EducationSection.vue'
import GallerySection  from '../sections/GallerySection.vue'
import ContactSection  from '../sections/ContactSection.vue'
import FooterBar       from '../sections/FooterBar.vue'

import { useScrollReveal }   from '../composables/useScrollReveal.js'
import { useCountAnimation } from '../composables/useCountAnimation.js'
import { useActiveNav }      from '../composables/useActiveNav.js'

useScrollReveal()
useCountAnimation()
useActiveNav()
</script>
