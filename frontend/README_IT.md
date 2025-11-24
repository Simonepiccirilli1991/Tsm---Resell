# Documentazione Servizio Frontend (Resell Frontend)

## Panoramica
Il microservizio `frontend` fornisce l'interfaccia utente web per l'applicazione Resell. È realizzato con Spring Boot e Thymeleaf, offrendo pagine HTML renderizzate lato server per interagire con il sistema.

## Tecnologie
- Java 25
- Spring Boot 3.5.5
- Spring Web
- Thymeleaf (Template Engine)
- Bootstrap 5.3.0 (CDN)
- Lombok

## Interfaccia Utente (Pagine)

### Home (`/`)
Pagina di atterraggio che fornisce i link di navigazione alle funzionalità principali.

### Aggiungi Carta (`/carte/aggiungi`)
Form per l'inserimento di nuove carte nel sistema.
- Campi: Nome, Codice, Quantità, Prezzo Singolo, ecc.
- Invia i dati all'orchestrator per il salvataggio.

### Filtra Carte (`/carte/filtering`)
Pagina per ricercare e visualizzare le carte presenti nel database.
- Permette di filtrare per nome.
- Visualizza i risultati in una tabella.

### Inventario (`/inventario`)
Pagina per visualizzare lo stato dell'inventario.
- Mostra la quantità disponibile per gli acquisti registrati.

## Componenti Principali

### FrontendController
Gestisce le rotte HTTP per le pagine web. Prepara i modelli (Model) con i dati da visualizzare nelle view Thymeleaf.

### OrchestratorClient
Classe client che comunica con il servizio `orchestrator`. Inoltra le richieste di aggiunta e ricerca dati.

## Configurazione
- **Porta**: 8082
- **URL Servizio Orchestrator**: `http://localhost:8081` (configurabile in `application.properties`)
