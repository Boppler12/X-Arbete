<template>
  <div class="app-shell">
    <header class="site-header">
      <RouterLink to="/">3PL matcher</RouterLink>

      <nav aria-label="Huvudmeny">
        <RouterLink to="/">Startsida</RouterLink>
        <RouterLink to="/login">Logga in</RouterLink>
        <RouterLink to="/dashboard">Dashboard</RouterLink>
        <RouterLink to="/privacy">Integritetspolicy</RouterLink>
        <RouterLink to="/annons">Annonser</RouterLink>
      </nav>
    </header>

    <RouterView />
  </div>
</template>

<style scoped>
:global(body) {
  margin: 0;
}

.app-shell {
  min-height: 100vh;
  background:
    linear-gradient(rgb(0 0 0 / 35%), rgb(0 0 0 / 35%)),
    url('../src/assets/Lager.png') center / cover no-repeat;
}

.site-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 1rem;
  padding: 1rem 2rem;
}

.site-header :deep(a) {
  color: white;
  text-decoration: none;
}

.site-header :deep(a:hover),
.site-header :deep(a:focus-visible) {
  text-decoration: underline;
}

nav {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
}

.router-link-exact-active {
  font-weight: bold;
}
</style>