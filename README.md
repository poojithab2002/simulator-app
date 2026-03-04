# Startup Simulator

---

## Tech Stack

**Backend**
- Java 21
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- H2 Database

**Frontend**
- Angular 18
- TypeScript
- HTTP Interceptors for JWT

---

## Project Structure

```
backend/
   Spring Boot application

frontend/
   Angular UI
```

---

## Prerequisites

Install the following:

- Java 21
- Maven
- Node.js (v20+)
- Angular CLI

Install Angular CLI if needed:

```bash
npm install -g @angular/cli@18
```

---

## Running the Backend

Navigate to the backend folder:

```bash
cd simulator
```
Build Spring Boot application:

```bash
mvn clean install
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Backend will start at:

```
http://localhost:8080
```

---

## Running the Frontend

Navigate to the Angular project:

```bash
cd simulator-ui
```

Install dependencies:

```bash
npm install
```

Start the Angular development server:

```bash
ng serve
```

Frontend will run at:

```
http://localhost:4200
```

---

## Login Credentials

Default user:

```
username: demo
password: demo123
```

---

## API Endpoints

### Login

```
POST /api/auth/login
```

### Get Game State

```
GET /api/game/state
```

### Advance Simulation

```
POST /api/game/advance
```

All protected endpoints require:

```
Authorization: Bearer <token>
```

---

## Database

The application uses an **H2 in-memory database**.

Data resets when the application restarts.

---

## Features

- JWT authentication
- Quarterly decision simulation
- Revenue and company metrics dashboard
- Dynamic office visualization for engineering and sales teams
- REST API backend with Angular frontend
