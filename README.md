# cmpe273-week1-lab1

## What makes this distributed?

This project is a distributed system because it consists of two independent microservices (Service-A and Service-B) that communicate over the network via HTTP. Each service runs on a separate port and Service-B depends on Service-A to fulfill certain requests. The project demonstrates key distributed system concerns like service availability, timeout handling, and error propagation when one service becomes unavailable.

----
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

- Java 17 or higher installed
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
| GET    | /echo?msg=  | Echo back a message            | `msg` (required, string)  |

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
| GET    | /call-echo?msg=| Call Service-A's echo endpoint and return response    | `msg` (required, string)  |

**Example:**
```
GET http://localhost:8081/call-echo?msg=world
Response: {"service":"B","fromA":{"service":"A","echo":"world"}}
```

---

**Note:** Start service-a before service-b.


## Success + failure proofs

### scenarios 
1. Service A is up
2. /health endpoint and /echo endpoint working as expected with logs in terminal
3. Bad request when msg is empty
<img width="2598" height="1452" alt="image" src="https://github.com/user-attachments/assets/00eabf75-9b5b-47a2-8555-82907f69b900" />

4. Service B is up
5. /health endpoint working as expected with logs
6. /call-echo?msg is calling Service A - logs are present in both service a and b
<img width="1880" height="722" alt="image" src="https://github.com/user-attachments/assets/9141754d-3868-49f8-85d3-4d42fa8b1ca1" />

Logs in both services 
<img width="2598" height="1740" alt="image" src="https://github.com/user-attachments/assets/a72805ff-c8c9-4a4b-9c2e-7f13006eab31" />

7. msg parameter empty , service B throws an error with status 400
<img width="2570" height="994" alt="image" src="https://github.com/user-attachments/assets/3b93b331-865c-4348-a35f-fab791d658ee" />

8. Stop service A, call-echo endpoint returns 503 when Service A is unavilable with exception logs
<img width="2570" height="1456" alt="image" src="https://github.com/user-attachments/assets/ef98c656-230a-47e7-ade8-2ac1c01c2a9c" />

9. Interrupt Service A, call-echo endpoint, returns 503 with error Time Out when service A request times out  with exception logs
<img width="2570" height="1456" alt="image" src="https://github.com/user-attachments/assets/2dfdeb4e-84cd-41e1-88ce-cb4ae98268bd" />







