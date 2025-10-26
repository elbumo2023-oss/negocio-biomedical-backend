🏥 Biomedical Business - Backend

Biomedical Business is a full-featured backend application built with Spring Boot 3 for managing the operations of a biomedical engineering and hospital consultancy company.  
It provides complete CRUD functionality for clients, products, services, invoices, and internal messaging between users and administrators.

---

🚀 Main Features

- 🔐 Authentication & Authorization with JWT
- 👥 User and Role management (Admin / User)
- 🧾 CRUD for Clients, Products, Services, and Invoices
- 💬 Real-time messaging system using WebSocket (STOMP + SockJS)
- 💾 Data persistence with JPA / Hibernate
- ⚙️ Security layer with Spring Security + BCrypt
- 🌐 Ready for VPS deployment (Ubuntu 24.04 + Java 21)

---

🧩 Tech Stack

| Layer      | Technologies                                           |
| ---------- | ------------------------------------------------------ |
| Backend    | Java 21, Spring Boot 3, Spring Security, JPA/Hibernate |
| Database   | MySQL                                                  |
| Security   | JWT, BCryptPasswordEncoder                             |
| Messaging  | WebSocket (STOMP / SockJS)                             |
| Deployment | VPS (Ubuntu 24.04), Amazon Corretto JDK 21             |

---

🗂️ Project Structure

negocio-backend/
├── src/
│ ├── main/
│ │ ├── java/com/example/negocio_backend/
│ │ │ ├── Controllers/
│ │ │ ├── Entities/
│ │ │ ├── Repositories/
│ │ │ ├── Security/
│ │ │ ├── Services/
│ │ │ └── NegocioBackendApplication.java
│ │ └── resources/
│ │ ├── import.sql
│ │ └── application.example.properties
└── pom.xml

yaml
Copiar código

---

📡 Main Endpoints

| Method | Endpoint                                | Description                              |
| ------ | --------------------------------------- | ---------------------------------------- |
| `POST` | `/api/auth/login`                       | Authenticate user and generate JWT token |
| `GET`  | `/api/clients`                          | Retrieve all clients                     |
| `POST` | `/api/clients`                          | Create a new client                      |
| `GET`  | `/api/products`                         | Retrieve all products                    |
| `POST` | `/api/invoices`                         | Create a new invoice                     |
| `GET`  | `/api/messages/{senderId}/{receiverId}` | Get chat messages between users          |

---

⚙️ Local Setup

1. Clone the repository
   ```bash
   git clone https://github.com/YOUR_USERNAME/negocio-backend.git
   cd negocio-backend
   Create the file src/main/resources/application.properties
   based on application.example.properties, and configure your database credentials and JWT secret.
   ```

Build and run the project:

bash
Copiar código
mvn clean package -DskipTests
java -jar target/negocio-backend.jar
🌍 Deployment
Currently deployed on a VPS server (Ubuntu 24.04):

cpp
Copiar código
http://93.127.135.191:8080
👨‍💻 Author
José Morán
Full Stack Developer | Java • Spring Boot • React
📧 Email: josemoran.dev@gmail.com
💼 Freelancer Profile (optional)
