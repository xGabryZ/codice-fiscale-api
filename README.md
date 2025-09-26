# Codice Fiscale API

Piccola API Spring Boot per estrarre la data di nascita e l'età da un codice fiscale italiano.
# Codice Fiscale API

API REST in **Spring Boot** che, dato un codice fiscale italiano valido, restituisce:

- **Data di nascita**
- **Età**

Il codice fiscale deve essere **in formato corretto** (16 caratteri, lettere e numeri secondo le regole italiane).  
Se il codice fiscale non è valido, l’API restituirà un **errore HTTP 400** con un messaggio chiaro.

---

## Avvio

1. `mvn clean package`
2. `mvn spring-boot:run`
3. Aprire `http://localhost:8080/swagger-ui/index.html` per testare l'endpoint.

---

## Endpoint

`GET /api/codice-fiscale?cf={codiceFiscale}`

Risposta in caso di successo:
```json
{
  "dataNascita": "1985-08-01",
  "eta": 40
}

```
Risposta in caso di errore (codice fiscale non valido):
```json
{
  "errore": "Formato del codice fiscale non valido"

}
```