## Overview

SmartPay is a Spring Boot backend application that intelligently routes payment requests across multiple payment gateways such as HDFC, ICICI, and Stripe.

The routing engine selects the healthiest gateway using success rate and latency metrics while automatically avoiding unhealthy gateways through a Circuit Breaker pattern.

The project demonstrates backend system design concepts commonly used in fintech applications.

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

## Architecture

Client
   │
   ▼
Payment Controller
   │
   ▼
Payment Service
   │
   ▼
Routing Engine
   │
   ├── ICICI
   ├── HDFC
   └── Stripe

          │
          ▼
   Metrics Service
          │
          ▼
 Circuit Breaker

 ## Swagger Documentation

![Swagger](screenshots/swagger.png)
