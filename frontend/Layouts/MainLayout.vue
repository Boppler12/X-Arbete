<script setup>
import router from './router/index.js';
import HomeView from './views/HomeView.vue'
import lagerBild from '../assets/Lager.png'
</script>


<template>
  <header class="site-header">
    <RouterLink to="/">3PL matcher</RouterLink>

    <nav aria-label="Huvudmeny">
      <RouterLink to="/">Startsida</RouterLink>
      <RouterLink to="/login">Logga in</RouterLink>
      <RouterLink to="/dashboard">Dashboard</RouterLink>
    </nav>

    <img :src="lagerBild" alt="Lagerbild" />


  </header>

  <RouterView />
</template>

<style scoped>
.site-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 1rem;
  padding: 1rem 2rem;
  background: white;
}

nav {
  display: flex;
  gap: 1rem;
}

.router-link-active {
  font-weight: bold;
}
</style>