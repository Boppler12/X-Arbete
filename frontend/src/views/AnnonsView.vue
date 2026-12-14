<script setup>
import { onMounted, reactive, ref } from 'vue'

const apiUrl = 'http://localhost:8080/api/annonser'
const annonser = ref([])
const felmeddelande = ref('')
const bekräftelse = ref('')
const skickar = ref(false)

const form = reactive({
  lagerhusId: '',
  title: '',
  description: '',
  spacesAvailable: 1,
  pricePerMonth: '',
  availableFrom: '',
  availableTo: '',
})

async function hamtaAnnonser() {
  felmeddelande.value = ''

  try {
    const response = await fetch(apiUrl)

    if (!response.ok) {
      throw new Error(`Servern svarade med ${response.status}`)
    }

    annonser.value = await response.json()
  } catch (error) {
    felmeddelande.value = `Kunde inte hämta annonser: ${error.message}`
  }
}

async function skapaAnnons() {
  skickar.value = true
  felmeddelande.value = ''
  bekräftelse.value = ''

  try {
    const response = await fetch(apiUrl, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        ...form,
        lagerhusId: Number(form.lagerhusId),
        spacesAvailable: Number(form.spacesAvailable),
        pricePerMonth: Number(form.pricePerMonth),
      }),
    })

    if (!response.ok) {
      throw new Error(`Servern svarade med ${response.status}`)
    }

    bekräftelse.value = 'Annonsen skapades!'
    form.title = ''
    form.description = ''
    form.pricePerMonth = ''
    form.availableFrom = ''
    form.availableTo = ''

    await hamtaAnnonser()
  } catch (error) {
    felmeddelande.value = `Kunde inte skapa annonsen: ${error.message}`
  } finally {
    skickar.value = false
  }
}

onMounted(hamtaAnnonser)
</script>

<template>
  <main class="annons-page">
    <h1>Annonser</h1>

    <form class="annons-form" @submit.prevent="skapaAnnons">
      <h2>Skapa annons</h2>

      <label>
        Lagerhus-ID
        <input v-model.number="form.lagerhusId" type="number" min="1" required />
      </label>

      <label>
        Titel
        <input v-model="form.title" type="text" required />
      </label>

      <label class="full-width">
        Beskrivning
        <textarea v-model="form.description" required></textarea>
      </label>

      <label>
        Tillgängliga platser
        <input v-model.number="form.spacesAvailable" type="number" min="1" required />
      </label>

      <label>
        Pris per månad
        <input v-model.number="form.pricePerMonth" type="number" min="0.01" step="0.01" required />
      </label>

      <label>
        Tillgänglig från
        <input v-model="form.availableFrom" type="date" required />
      </label>

      <label>
        Tillgänglig till
        <input
          v-model="form.availableTo"
          type="date"
          :min="form.availableFrom"
          required
        />
      </label>

      <button class="full-width" type="submit" :disabled="skickar">
        {{ skickar ? 'Skickar...' : 'Skapa annons' }}
      </button>

      <p v-if="bekräftelse" class="message">{{ bekräftelse }}</p>
      <p v-if="felmeddelande" class="error" role="alert">{{ felmeddelande }}</p>
    </form>

    <section class="annonslista">
      <h2>Publicerade annonser</h2>

      <p v-if="annonser.length === 0">Inga annonser att visa ännu.</p>

      <article v-for="annons in annonser" :key="annons.id" class="annonskort">
        <h3>{{ annons.title }}</h3>
        <p>{{ annons.description }}</p>
        <p>{{ annons.pricePerMonth }} kr/månad</p>
        <p>{{ annons.spacesAvailable }} platser</p>
        <p>{{ annons.availableFrom }} – {{ annons.availableTo }}</p>
      </article>
    </section>
  </main>
</template>

<style scoped>
.annons-page {
  max-width: 900px;
  margin: 0 auto;
  padding: 2rem;
}

h1,
h2 {
  color: white;
}

.annons-form,
.annonskort {
  padding: 1.5rem;
  border-radius: 12px;
  background: white;
  color: #222;
}

.annons-form {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 1rem;
}

.annons-form h2,
.full-width,
.message,
.error {
  grid-column: 1 / -1;
}

label {
  display: grid;
  gap: 0.4rem;
}

input,
textarea,
button {
  box-sizing: border-box;
  width: 100%;
  padding: 0.7rem;
  font: inherit;
}

textarea {
  min-height: 100px;
  resize: vertical;
}

button {
  cursor: pointer;
}

button:disabled {
  cursor: wait;
}

.annonslista {
  margin-top: 2rem;
}

.annonskort {
  margin-top: 1rem;
}

.error {
  color: #b00020;
}

@media (max-width: 600px) {
  .annons-form {
    grid-template-columns: 1fr;
  }
}
</style>