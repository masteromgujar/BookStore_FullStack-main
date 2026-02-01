📚 BookStore – Full Stack Web Application

A complete Book Store Management System developed as a Java Full Stack project using Spring Boot, React, and PostgreSQL.
This project focuses on real-world backend APIs, authentication, database design, and a modern frontend UI.

The goal of this project was not just to make things work, but to understand how a production-style full stack application is structured and connected end-to-end.

👨‍💻 Developed By

Om Gujar
GitHub: https://github.com/masteromgujar

🧠 Project Overview

This application allows users to:

Browse books

Register & log in securely

Check out and return books

Write and view reviews

Participate in discussions

Pay fees (Stripe integration)

Admins can manage books, quantities, and discussions

The backend exposes REST APIs secured with JWT authentication, while the frontend consumes these APIs using React + TypeScript.

🛠 Tech Stack
Backend

Java

Spring Boot

Spring Security (JWT)

Hibernate / JPA

PostgreSQL

Maven

Frontend

React

TypeScript

Vite

Tailwind CSS

Other Tools

Docker & Docker Compose

Stripe API (test mode)

Swagger / OpenAPI

🔐 Authentication & Security

JWT-based authentication

Role-based access (USER / ADMIN)

Secure API endpoints using Spring Security

Passwords stored securely (hashed)

🗄 Database Design

PostgreSQL as the main database

Proper relational schema with constraints

Tables include:

person

book

genre

checkout

review

discussion

payment

history_record

Database schema and initial data are managed using schema.sql and data.sql.

⚙️ How to Run the Project Locally
Prerequisites

Java 17+

Node.js

PostgreSQL

Maven

Docker (optional)

Backend Setup
cd BookStore_Backend
mvn clean install
mvn spring-boot:run


Backend will run on:

http://localhost:8080

Frontend Setup
cd BookStore_Frontend
npm install
npm run dev


Frontend will run on:

http://localhost:5173

Docker (Optional)

You can also run the entire application using:

docker-compose up

📄 API Documentation

Swagger UI is available at:

http://localhost:8080/swagger-ui.html


This helps in testing and understanding all backend APIs.
