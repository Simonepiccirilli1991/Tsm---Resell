# Documentazione Completa Sistema Resell

## Introduzione
Il sistema Resell è un'applicazione distribuita a microservizi per la gestione della rivendita di carte collezionabili e prodotti correlati. Il sistema è composto da tre servizi principali che collaborano per fornire le funzionalità di gestione inventario e catalogo.

## Architettura del Sistema

Il sistema segue un'architettura a tre livelli basata su microservizi:

1.  **Frontend Service (UI Layer)**
    - **Porta**: 8082
    - **Tecnologia**: Spring Boot + Thymeleaf
    - **Ruolo**: Interfaccia utente. Non comunica mai direttamente con il DB, ma passa sempre attraverso l'Orchestrator.

2.  **Orchestrator Service (Middleware Layer)**
    - **Porta**: 8081
    - **Tecnologia**: Spring Boot REST API
    - **Ruolo**: Punto di ingresso per le API. Gestisce la logica di business e l'orchestrazione delle chiamate verso il DB. Disaccoppia il frontend dalla persistenza.

3.  **DB Service (Data Layer)**
    - **Porta**: 8080
    - **Tecnologia**: Spring Boot + Spring Data JPA + H2
    - **Ruolo**: Proprietario dei dati. Gestisce l'accesso diretto al database e le entità di dominio.

### Flusso dei Dati
`Utente` -> `Frontend` -> `Orchestrator` -> `DB`

## Guida all'Avvio

Per avviare l'intero sistema, è necessario eseguire i tre servizi nel seguente ordine (consigliato):

1.  **Avvio DB Service**
    - Assicurarsi che la porta 8080 sia libera.
    - Eseguire il servizio `db`.

2.  **Avvio Orchestrator Service**
    - Assicurarsi che la porta 8081 sia libera.
    - Spostarsi nella cartella `/orchestrator`.
    - Eseguire: `./mvnw spring-boot:run`

3.  **Avvio Frontend Service**
    - Assicurarsi che la porta 8082 sia libera.
    - Spostarsi nella cartella `/frontend`.
    - Eseguire: `./mvnw spring-boot:run`

4.  **Accesso**
    - Aprire il browser all'indirizzo: [http://localhost:8082](http://localhost:8082)

## Funzionalità Principali

- **Gestione Carte**: Inserimento di nuove carte (singole o box) con dettagli su gradazione, espansione e prezzi.
- **Ricerca**: Filtraggio delle carte per nome e altri criteri.
- **Inventario**: Visualizzazione delle quantità disponibili e vendute per i prodotti.

## Requisiti di Sistema
- Java 25 installato.
- Maven (o utilizzare il wrapper `mvnw` incluso nei progetti).
