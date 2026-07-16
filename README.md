# SmartPay – Intelligent Payment Gateway Routing System

SmartPay is a Spring Boot based intelligent payment routing system.

## Features

- Multiple Payment Gateways (HDFC, ICICI, Stripe)
- Intelligent Routing Engine
- Circuit Breaker Pattern
- Gateway Metrics Tracking
- Transaction History
- REST APIs
- Swagger UI
- Maven Build

## Tech Stack

- Java 21
- Spring Boot
- Maven
- REST API
- Swagger/OpenAPI

## APIs

POST /payment

GET /transactions

GET /metrics

## Run

```bash
mvn spring-boot:run
```

Swagger

```
http://localhost:8080/swagger-ui/index.html
```

## Project Structure

controller

service

gateway

repository

model

circuitbreaker

config
