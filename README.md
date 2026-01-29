# Grocery Shopping App

Eine REST API für die Verwaltung von Einkaufslisten, entwickelt als Universitätsprojekt für "Methoden und Techniken professioneller Programmierung".

## Projektübersicht

Diese Anwendung demonstriert eine saubere, professionelle Backend-Architektur mit:
- **Onion Architecture** (Domain-Driven Design)
- **REST Level 2** nach Richardson Maturity Model
- **Spring Boot 4.0.2** mit modernen Best Practices
- **H2 In-Memory Database** für einfaches Testing

## Architektur

```
┌─────────────────────────────────────────┐
│           API Layer (REST)              │
│    Controllers, Exception Handling      │
├─────────────────────────────────────────┤
│        Application Layer                │
│      Use Cases, DTOs, Services          │
├─────────────────────────────────────────┤
│      Infrastructure Layer               │
│   JPA Entities, Repositories, Mappers   │
├─────────────────────────────────────────┤
│          Domain Layer                   │
│  Business Logic, Domain Models (pure)   │
└─────────────────────────────────────────┘
```

**Kernprinzipien:**
- Dependency Inversion: Domain hat keine Abhängigkeiten
- Separation of Concerns: Klare Layer-Trennung
- Single Responsibility: Jede Klasse hat einen Zweck

## Schnellstart

### Voraussetzungen
- Java 17+
- Maven 3.6+

### Anwendung starten

```bash
# Mit Maven starten
mvn clean package
mvn spring-boot:run
```

Die Anwendung läuft auf: **http://localhost:8080**

### H2 Console
Zugriff auf die Datenbank: **http://localhost:8080/h2-console**
- **JDBC URL:** `jdbc:h2:mem:grocerydb`
- **Username:** `sa`
- **Password:** (leer)

## API Endpunkte

### Users
| Methode | Endpunkt | Beschreibung |
|---------|----------|--------------|
| POST | `/users` | Neuen User erstellen |
| GET | `/users` | Alle Users abrufen |
| GET | `/users/{userId}` | User nach ID abrufen |
| DELETE | `/users/{userId}` | User löschen |

### Shopping Lists
| Methode | Endpunkt | Beschreibung |
|---------|----------|--------------|
| POST | `/users/{userId}/shopping-lists` | Neue Liste erstellen |
| GET | `/users/{userId}/shopping-lists` | Listen eines Users |
| GET | `/shopping-lists/{shoppingListId}` | Liste nach ID |
| PUT | `/shopping-lists/{shoppingListId}` | Liste aktualisieren |
| DELETE | `/shopping-lists/{shoppingListId}` | Liste löschen |

### Items
| Methode | Endpunkt | Beschreibung |
|---------|----------|--------------|
| POST | `/shopping-lists/{shoppingListId}/items` | Item hinzufügen |
| GET | `/shopping-lists/{shoppingListId}/items` | Alle Items einer Liste |
| PUT | `/shopping-lists/{shoppingListId}/items/{itemId}` | Item aktualisieren |
| DELETE | `/shopping-lists/{shoppingListId}/items/{itemId}` | Item löschen |

### Beispiel-Request

```bash
# User erstellen
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Max Mustermann"}'

# Shopping List erstellen
curl -X POST http://localhost:8080/users/{userId}/shopping-lists \
  -H "Content-Type: application/json" \
  -d '{"name":"Wocheneinkauf"}'

# Item hinzufügen
curl -X POST http://localhost:8080/shopping-lists/{listId}/items \
  -H "Content-Type: application/json" \
  -d '{"name":"Milch","quantity":2}'
```

## Technologie-Stack

| Komponente | Technologie |
|------------|-------------|
| Framework | Spring Boot 4.0.2 |
| Java Version | 17 |
| Build Tool | Maven |
| Database | H2 (In-Memory) |
| ORM | Hibernate 7.2.1 |
| REST | Spring Web MVC |
| JSON | Jackson 3.0.4 |
| Utilities | Lombok |

## Projektstruktur

```
src/main/java/com/master/groceryshopping/
├── domain/                    # Domain Layer (keine Dependencies)
│   ├── model/                # Domain Models (User, ShoppingList, Item)
│   ├── repository/           # Repository Interfaces
│   └── exception/            # Domain Exceptions
├── application/              # Application Layer
│   ├── usecase/             # Services (Business Logic)
│   └── dto/                 # Data Transfer Objects
├── infrastructure/           # Infrastructure Layer
│   ├── persistence/jpa/     
│   │   ├── entity/          # JPA Entities
│   │   └── repository/      # Repository Implementations
│   └── mapper/              # Domain ↔ Entity Mapper
└── api/rest/                # API Layer
    ├── controller/          # REST Controllers
    └── exception/           # Exception Handler
```

## Dokumentation

- **API Spec:** `groceryshoppingAPI.yaml` (OpenAPI 3.0.3)
- **Architektur:** `ARC42_Dokumentation.md`
- **Quickstart:** `QUICKSTART.md`

## REST Maturity Model Level 2

Die API erfüllt **RMM Level 2**:
- Resource-orientierte URIs (`/users/{id}`, `/shopping-lists/{id}`)
- HTTP Verben (GET, POST, PUT, DELETE)
- HTTP Status Codes (200, 201, 204, 400, 404)
- Location Headers bei 201 Created
- Content Negotiation (application/json)