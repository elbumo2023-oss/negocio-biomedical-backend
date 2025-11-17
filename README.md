🏥 VITANOVA – Biomedical Business Backend

VITANOVA es un backend completo construido con Spring Boot 3 para gestionar la operación de una empresa real de ingeniería biomédica y consultoría hospitalaria.

Incluye autenticación segura, CRUD completos, mensajería en tiempo real, recuperación de contraseña, y está totalmente preparado para despliegue en VPS.

🚀 Características principales

🔐 Autenticación & Autorización con JWT

👥 Gestión completa de usuarios y roles (Admin / User)

🧾 CRUD profesional para:

Clientes

Productos

Servicios

Facturas

Mensajes internos

💬 Chat en tiempo real con WebSocket (STOMP + SockJS)

📧 Sistema de recuperación de contraseña por email

💾 Persistencia con JPA / Hibernate

⚙️ Spring Security + BCrypt

🌐 Listo para despliegue en producción (VPS Ubuntu 24.04)

🧩 Tech Stack
Capa Tecnologías
Backend Java 21, Spring Boot 3, Spring Security, JPA/Hibernate
Database MySQL
Security JWT, BCryptPasswordEncoder
Messaging WebSocket (STOMP / SockJS)
Deployment VPS Ubuntu 24.04, Nginx, Amazon Corretto 21
Email Gmail SMTP (App Password)
📁 Estructura del Proyecto
negocio-backend/
├── src/
│ ├── main/
│ │ ├── java/com/example/negocio_backend/
│ │ │ ├── controllers/
│ │ │ ├── entities/
│ │ │ ├── repositories/
│ │ │ ├── security/
│ │ │ ├── services/
│ │ │ └── NegocioBackendApplication.java
│ │ └── resources/
│ │ ├── import.sql
│ │ ├── application.properties
│ │ └── application.example.properties
└── pom.xml

📡 Endpoints principales
Método Endpoint Descripción
POST /auth/login Autenticación y obtención de JWT
POST /auth/register Registro de usuarios
POST /auth/recover-password Nueva contraseña enviada por email
GET /api/clients Obtener todos los clientes
POST /api/clients Crear un cliente
GET /api/products Obtener productos
POST /api/invoices Crear factura
GET /api/messages/{senderId}/{receiverId} Obtener mensajes del chat
POST /ws-chat/send Enviar mensaje vía WebSocket

👨‍💻 Autor
José Morán
Full Stack Developer — Java • Spring Boot • React
