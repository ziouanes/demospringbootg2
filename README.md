# Banking Management App (Spring Boot)

A server-rendered banking management web application built with Spring Boot, Spring Data JPA, Thymeleaf and MySQL. It lets you manage clients, their bank accounts and the deposit/withdrawal operations on those accounts. The user interface is in French.

## Features

- **Client management**: list, create, edit and delete clients (last name, first name, address, phone number).
- **Account management**: list accounts, create an account linked to an existing client (the creation date is set automatically) and delete accounts.
- **Operations per account**: view the operation history of an account and record new operations:
  - `VERSEMENT` (deposit) adds the amount to the account balance.
  - `RETRAIT` (withdrawal) subtracts the amount, and is rejected when the balance is insufficient.
- Delete confirmations for clients and accounts.
- Bootstrap 5 interface with Bootstrap Icons, a shared Thymeleaf layout and small UI effects (button ripple, row animations).
- Fixed `fr-FR` locale for dates and number formatting.

## Tech Stack

- Java 21
- Spring Boot 3.2.4 (Web, Data JPA, Thymeleaf, DevTools)
- Thymeleaf Layout Dialect
- Hibernate / JPA
- MySQL (MySQL Connector/J)
- Lombok
- Bootstrap 5.3 and Bootstrap Icons (loaded from a CDN)
- Maven (Maven Wrapper included)

## Project Structure

```
src/main/java/org/o7planning/demospringbootg2/
├── entities/        # JPA entities: Client, Compte (account), Operation
├── repositories/    # Spring Data JPA repositories
├── web/             # MVC controllers: Home, Client, Compte, Operation
└── Demospringbootg2Application.java
src/main/resources/
├── templates/       # Thymeleaf views: layout, clients, formClient, comptes, formCompte, operations
├── static/          # css/style.css, js/light-effects.js
└── application.properties
```

### Data Model

- `Client`: `codeClient`, `nomClient`, `prenomClient`, `adresseClient`, `numTelClient`; one client has many accounts.
- `Compte`: `numCompte` (account number, entered manually), `dateCreation`, `solde` (balance); belongs to one client and has many operations.
- `Operation`: `codeOperation`, `dateOperation`, `typeOperation` (`VERSEMENT` or `RETRAIT`), `montant` (amount); belongs to one account.

## Getting Started

### Prerequisites

- JDK 21
- A running MySQL server
- Maven 3.6+ (or use the included `mvnw` wrapper)

### Configuration

Edit `src/main/resources/application.properties` and set the datasource URL, username and password for your MySQL server. The default URL points to a `banque_db` database on `localhost` port `3307` and uses `createDatabaseIfNotExist=true`, so the database is created automatically. Tables are created and updated by Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

### Run

```bash
./mvnw spring-boot:run
```

Or build and run the JAR:

```bash
./mvnw clean package
java -jar target/demospringbootg2-0.0.1-SNAPSHOT.jar
```

The application starts on `http://localhost:8080`.

## Usage

| Route | Description |
| --- | --- |
| `GET /` | Redirects to the client list |
| `GET /clients` | List all clients |
| `GET /clients/new` | New client form |
| `GET /clients/edit/{id}` | Edit a client |
| `POST /clients/save` | Create or update a client |
| `GET /clients/delete/{id}` | Delete a client |
| `GET /comptes` | List all accounts |
| `GET /comptes/new` | New account form (choose the owning client) |
| `POST /comptes/save` | Create an account |
| `GET /comptes/delete/{id}` | Delete an account |
| `GET /operations/{numCompte}` | Account details and operation history |
| `POST /operations/save` | Record a deposit or withdrawal (`numCompte`, `typeOperation`, `montant`) |

If a withdrawal exceeds the balance, you are redirected back to the account page with `?error=insufficient_funds`.

## Troubleshooting

- **Port 8080 already in use**: add `server.port=8081` (or another free port) to `application.properties`.
- **Cannot connect to the database**: make sure MySQL is running and that the host, port and credentials in `application.properties` match your server.
