<script setup>
import lagerBild from '../assets/Lager.png'
import Login from '../components/login.vue'
</script>

<template>
  <main
      class="page"
      :style="{ backgroundImage: `linear-gradient(rgb(0 0 0 / 40%), rgb(0 0 0 / 40%)), url(${lagerBild})` }"
  >
    <section class="card">
      <h1>Logga in</h1>

      <Login />

      <p>Har du inget konto? <a href="#">Skapa konto</a></p>
    </section>
  </main>
</template>

<style scoped>
.page {
  min-height: 100vh;
  display: grid;
  place-items: center;
  box-sizing: border-box;
  padding: 1.5rem;
  background-size: cover;
  background-position: center;
}

.card {
  width: min(100%, 400px);
  box-sizing: border-box;
  padding: 2rem;
  border-radius: 12px;
  color: #222;
  background: rgb(255 255 255 / 94%);
}

form {
  display: grid;
  gap: 0.75rem;
}

input,
button {
  padding: 0.75rem;
}
</style>