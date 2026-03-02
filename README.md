# 🏦 Banking Application - Spring Boot

A modern banking management system built with Spring Boot, JPA, Thymeleaf, and MySQL.

## ✨ Features

- **Client Management**: Create, view, edit, and delete bank clients
- **Account Management**: Manage bank accounts with real-time balance tracking
- **Operations**: Support for deposits (VERSEMENT) and withdrawals (RETRAIT)
- **Responsive UI**: Modern, clean interface with Bootstrap 5
- **French Localization**: Full French language support with proper number formatting

## 🛠️ Technologies

- **Backend**: Spring Boot 3.2.4
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA / Hibernate
- **Template Engine**: Thymeleaf
- **Frontend**: Bootstrap 5, Bootstrap Icons
- **Build Tool**: Maven
- **Java Version**: 21

## 📋 Prerequisites

- JDK 21 or higher
- MySQL 8.0 or higher
- Maven 3.6+

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/demospringbootg2.git
cd demospringbootg2
```

### 2. Configure Database

Create a MySQL database or let the application create it automatically:

```sql
CREATE DATABASE banque_db;
```

Update `src/main/resources/application.properties` if needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/banque_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/demospringbootg2-0.0.1-SNAPSHOT.jar
```

### 5. Access the Application

Open your browser and navigate to:
```
http://localhost:8080
```

## 📁 Project Structure

```
demospringbootg2/
├── src/
│   ├── main/
│   │   ├── java/org/o7planning/demospringbootg2/
│   │   │   ├── entities/
│   │   │   │   ├── Client.java
│   │   │   │   ├── Compte.java
│   │   │   │   └── Operation.java
│   │   │   ├── repositories/
│   │   │   │   ├── ClientRepository.java
│   │   │   │   ├── CompteRepository.java
│   │   │   │   └── OperationRepository.java
│   │   │   ├── web/
│   │   │   │   ├── ClientController.java
│   │   │   │   ├── CompteController.java
│   │   │   │   ├── HomeController.java
│   │   │   │   └── OperationController.java
│   │   │   └── Demospringbootg2Application.java
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── clients.html
│   │       │   ├── comptes.html
│   │       │   ├── formClient.html
│   │       │   ├── formCompte.html
│   │       │   ├── layout.html
│   │       │   └── operations.html
│   │       ├── static/
│   │       │   ├── css/style.css
│   │       │   └── js/light-effects.js
│   │       └── application.properties
├── pom.xml
└── README.md
```

## 🎯 Key Features Explained

### Client Management
- View all registered clients
- Add new clients with personal information
- Edit existing client details
- Delete clients (with confirmation)

### Account Management
- Create bank accounts linked to clients
- View account details and balances
- Real-time balance updates
- Account deletion with safety checks

### Operations
- **Deposits (VERSEMENT)**: Add money to accounts
- **Withdrawals (RETRAIT)**: Remove money from accounts
- Insufficient funds protection
- Complete transaction history
- Color-coded operations (green for deposits, red for withdrawals)

## 🔧 Configuration

### Database Configuration
Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3307/banque_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Locale Configuration
The application is configured for French (France) locale with standard numerals:
```properties
spring.web.locale=fr_FR
```

## 🐛 Troubleshooting

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Database Connection Issues
- Ensure MySQL is running
- Verify database credentials
- Check if the port is correct (default: 3306, project uses: 3307)

## 📝 License

This project is for educational purposes.

## 👨‍💻 Author

Developed as a Spring Boot demonstration project.

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- Bootstrap team for the UI components
- Thymeleaf team for the template engine

