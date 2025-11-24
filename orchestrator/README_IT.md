# Documentazione Servizio Orchestrator (Resell Orchestrator)

## Panoramica
Il microservizio `orchestrator` agisce come middleware tra il Frontend e il servizio DB. Il suo ruolo è quello di ricevere le richieste dal client, eventualmente elaborarle o aggregarle, e inoltrarle al servizio di persistenza.

## Tecnologie
- Java 25
- Spring Boot 3.5.5
- Spring Web
- RestTemplate
- Lombok

## Architettura
L'orchestrator non possiede un proprio database. Si affida al servizio `db` per tutte le operazioni sui dati.

## Componenti Principali

### HandlerController (`/api/v1/handler`)
Espone gli endpoint che vengono consumati dal Frontend.
- **POST `/carte/aggiungi`**: Riceve la richiesta di aggiunta carta e la inoltra al DB.
- **POST `/carte/filtering`**: Riceve i filtri per le carte e interroga il DB.
- **POST `/inventario/filtering`**: Riceve la richiesta per l'inventario e interroga il DB.

### DbClient
Classe responsabile della comunicazione HTTP con il servizio `db`. Utilizza `RestTemplate` per effettuare le chiamate.

## Modelli Dati
Il servizio replica i DTO (Data Transfer Objects) del servizio DB per garantire la compatibilità nelle richieste e risposte:
- `Carte`
- `InventarioAcquisti`
- `AggiungiCarteRequest` / `Response`
- `FilterCarteRequest` / `Response`
- `RetriveInventaroRequest` / `RetriveInventarioResponse`

## Configurazione
- **Porta**: 8081
- **URL Servizio DB**: `http://localhost:8080` (configurabile in `application.properties`)
