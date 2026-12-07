<template>
  <main class="privacy-page">
    <h1>Integritetspolicy</h1>
    <p class="intro">
      Här beskriver vi vilka personuppgifter 3PL Matcher hanterar och varför.
    </p>

    <section class="privacy-grid" aria-label="Information om personuppgifter">
      <article class="privacy-card">
        <h2>Vilka uppgifter hanterar vi?</h2>
        <p>Vi hanterar uppgifter som behövs för att koppla användare till företag och hantera annonser.</p>

        <details>
          <summary>Läs mer</summary>
          <p>
            Det kan omfatta företagets organisationsnummer, anställningsnummer
            och kontaktuppgifter som du lämnar, exempelvis telefonnummer.
            Anställningsnumret används för att koppla ditt användarkonto till
            rätt företag. Om det kan kopplas till dig räknas det som en
            personuppgift.
          </p>
        </details>
      </article>

      <article class="privacy-card">
        <h2>Varför använder vi uppgifterna?</h2>
        <p>Uppgifterna hjälper oss att hantera annonser och matcha säljare med köpare.</p>

        <details>
          <summary>Läs mer</summary>
          <p>
            3PL Matcher använder uppgifterna för att hantera konton och
            företagsannonser samt förmedla matchning och kommunikation mellan
            säljare och köpare.
          </p>
          <p>
            Rättslig grund för respektive ändamål:
            [Ange den rättsliga grund ni har bedömt gäller.]
          </p>
          <p>
            Kreditupplysning är inte en aktiv funktion ännu. Om den införs
            behöver informationen uppdateras innan uppgifterna behandlas för
            det ändamålet.
          </p>
        </details>
      </article>

      <article class="privacy-card">
        <h2>Lagring och dina rättigheter</h2>
        <p>Du kan kontakta oss med frågor om dina personuppgifter.</p>

        <details>
          <summary>Läs mer</summary>
      <p>
  Lagringstiden är inte fastställd i den här testversionen. Den informationen
  behöver fyllas i innan tjänsten används skarpt.
</p>

<p>
  Ansvarigt bolag: 3PL Matcher (testprojekt).<br />
  Kontakt: integritet@3plmatcher.test (testadress).
</p>

<p>
  Du kan begära information om vilka personuppgifter vi behandlar om dig och
  be oss rätta uppgifter som är felaktiga. I vissa fall kan du även begära att
  uppgifter raderas eller att behandlingen begränsas, eller invända mot viss
  behandling. Du kan också lämna klagomål till Integritetsskyddsmyndigheten
  (IMY).
</p>
        </details>
      </article>
    </section>
  </main>
</template>

<style scoped>
.privacy-page {
  max-width: 1100px;
  margin: 0 auto;
  padding: 2rem;
}

h1,
.intro {
  color: white;
  text-align: center;
}

.privacy-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 1.25rem;
  margin-top: 2rem;
}

.privacy-card {
  padding: 1.5rem;
  border-radius: 12px;
  color: #222;
  background: rgb(255 255 255 / 94%);
}

summary {
  margin-top: 1rem;
  cursor: pointer;
  font-weight: bold;
}

@media (max-width: 800px) {
  .privacy-grid {
    grid-template-columns: 1fr;
  }
}
</style>