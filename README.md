# cmpe273-week1-lab1

This project contains two Java microservices built with Spring Boot: **service-a** and **service-b**.

---

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **HTTP Client:** RestTemplate (Spring)
- **Logging:** SLF4J/Logback

---

## How to Run

### Prerequisites

- Java 11 or higher installed
- Maven installed

### Steps

#### 1. Service-A
```bash
cd service-a
mvn clean package
mvn spring-boot:run
```
- Runs on **port 8080** by default

#### 2. Service-B
Open a new terminal:
```bash
cd service-b
mvn clean package
mvn spring-boot:run
```
- Runs on **port 8081** by default
- Expects Service-A to be running at `http://localhost:8080`

---

## Endpoints

### Service-A

| Method | Endpoint    | Description                    | Parameters                |
|--------|-------------|--------------------------------|---------------------------|
| GET    | /health     | Health check                   | –                         |
| GET    | /echo       | Echo back a message            | `msg` (required, string)  |

**Example:**
```
GET http://localhost:8080/echo?msg=hello
Response: {"service":"A","echo":"hello"}
```

---

### Service-B

| Method | Endpoint      | Description                                           | Parameters                |
|--------|---------------|-------------------------------------------------------|---------------------------|
| GET    | /health       | Health check                                          | –                         |
| GET    | /call-echo    | Call Service-A's echo endpoint and return response    | `msg` (required, string)  |

**Example:**
```
GET http://localhost:8081/call-echo?msg=world
Response: {"service":"B","fromA":{"service":"A","echo":"world"}}
```

---

**Note:** Start service-a before service-b.