<script setup>
import lagerBild from '../assets/Lager.png'
</script>

<template>
  <main>
    <h1>Dashboard</h1>
    <p>Välkommen till din dashboard.</p>
    <p>här kommer ni kunna se din lagerinformation,</p>
    <img :src="lagerBild" alt="Lagerbild" />
  </main>
</template>