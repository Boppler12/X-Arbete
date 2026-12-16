<template>
  <form @submit.prevent="login">
    <div>
      <label for="email">E-post</label>
      <input id="email"
             v-model="email"
             type="email"
             placeholder="email"
             required
      />
    </div>
    <div>
      <label for="password">Lösenord</label>
      <input id="password"
             v-model="password"
             type="password"
             placeholder="password"
             required
      />
    </div>

    <button type="submit">Logga in</button>

    <p v-if="felmedelande"> {{ felmedelande }} </p>
  </form>
</template>

<script setup>
import {ref} from "vue"
import {useRouter} from "vue-router"

const router = useRouter()

const email = ref("")
const password = ref("")
const felmedelande = ref("")

async function login() {
  felmedelande.value = ""

  try {
    const response = await fetch("/api/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        username: email.value,
        password: password.value
      })
    })

    if (!response.ok) {
      felmedelande.value = "Felaktig inloggning kontrollera användarnamn och lösenord"
      return
    }

    const user = await response.json()

    localStorage.setItem("user", JSON.stringify(user))

    router.push("/dashboard")
  } catch (error) {
    felmedelande.value = "Kunde inte ansluta till servern"
  }
}
</script>