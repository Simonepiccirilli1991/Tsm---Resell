# Documentazione Servizio DB (Resell Db)

## Panoramica
Il microservizio `db` è il componente responsabile della persistenza dei dati. Gestisce le entità principali del sistema: Carte e Inventario. Espone API REST per permettere agli altri servizi di interagire con il database.

## Tecnologie
- Java 25
- Spring Boot 3.5.5
- Spring Data JPA
- H2 Database (In-memory, per default)
- Lombok

## Entità Principali

### Carte
Rappresenta le carte collezionabili o i box.
- **Campi principali**: `id`, `nome`, `codice`, `prezzoSingolo`, `quantita`, `tipoProdotto` (BOX/SINGOLA), `genereProdotto` (POKEMON, ONE_PIECE, ecc.), `cartaGradata` (booleano).

### InventarioAcquisti
Traccia gli acquisti e la disponibilità dei prodotti in magazzino.
- **Campi principali**: `id`, `nomeAcquisto`, `codiceProdotto`, `quantitaAcquistata`, `quantitaDisponbile`, `quantitaVenduta`.

## API Endpoints

### Carte Controller (`/api/v1/carte`)
- **POST `/aggiungi`**: Aggiunge una nuova carta al database.
    - **Body**: `AggiungiCarteRequest`
    - **Response**: `AggiungiCarteResponse`
- **POST `/filtering`**: Filtra le carte in base ai criteri specificati.
    - **Body**: `FilterCarteRequest`
    - **Response**: `FilterCarteResponse`

### Inventario Controller (`/api/v1/inventario`)
- **POST `/filtering`**: Recupera lo stato dell'inventario in base ai filtri.
    - **Body**: `RetriveInventaroRequest`
    - **Response**: `RetriveInventarioResponse`

## Configurazione
Il servizio gira di default sulla porta **8080**.
