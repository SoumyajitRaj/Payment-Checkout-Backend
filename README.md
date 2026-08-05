# Payment Checkout API

A Spring Boot REST API for creating Razorpay payment orders,
verifying payments, and managing transaction details.

## Features

- Create Razorpay payment orders
- Verify payment signatures
- Store transaction details
- Validate incoming requests
- Centralized exception handling
- RESTful API architecture

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Oracle
- Razorpay API
- Maven
- Swagger / OpenAPI
- Postman

## Project Architecture

```text
Controller → Service → Repository → Database
