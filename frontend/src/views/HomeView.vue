<script setup>
import lagerBild from '../assets/Lager.png'
</script>

<template>
  <main class="home">
    <h1>3PL matcher!</h1>

    <div class="intro-box">
      <p>
        Welcome to the 3PL matcher application. This tool helps you find the
        best third-party logistics providers for your business needs.
      </p>
      <p>
        Use the navigation menu to explore different features and get started
        with matching your logistics requirements.
      </p>
    </div>
    
    <section class="info-cards">
      <article class="info-card">
        <h2>What is 3PL?</h2>
        <p>Third-party logistics providers offer logistics services.</p>
      </article>

      <article class="info-card">
        <h2>How to Use</h2>
        <p>Follow these steps:</p>
        <ol>
          <li>Navigate to the "Match" section.</li>
          <li>Fill in your logistics requirements.</li>
          <li>Click "Find Matches".</li>
        </ol>
      </article>

      <article class="info-card">
        <h2>Contact Us</h2>
        <p>If you have any questions, please reach out to our support team.</p>
      </article>
    </section>
  </main>
</template>

<style scoped>
:global(body) {
  margin: 0;
}

.home {
  min-height: 100vh;
  box-sizing: border-box;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 3rem 1.5rem;
  color: white;
  background:
    linear-gradient(rgb(0 0 0 / 35%), rgb(0 0 0 / 35%)),
    url('../assets/Lager.png') center / cover no-repeat;
}

.info-cards {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 2rem;
  margin-top: 2rem;
}

.info-card {
  width: min(100%, 300px);
  box-sizing: border-box;
  padding: 1.5rem;
  border-radius: 12px;
  color: #222;
  background: rgb(255 255 255 / 90%);
}

h1 {
  margin: 0 0 2rem;
  text-align: center;
  font-size: 2.5rem;
}

.intro-box {
  width: min(100%, 700px);
  box-sizing: border-box;
  padding: 1.5rem;
  border-radius: 12px;
  color: #222;
  background: rgb(255 255 255 / 90%);
}
</style>