<script setup>
import lagerBild from '../assets/Lager.png'
</script>

<template>
  <main>
    <h1>Dashboard</h1>
    <p>Välkommen till din dashboard.</p>
    <p>Här kommer du kunna se din lagerinformation, Samma inkomst och vart ni har sålt eller köpt platser.</p>
    <img :src="lagerBild" alt="Lagerbild" />
  </main>
</template>