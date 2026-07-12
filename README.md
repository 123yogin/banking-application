# Banking Application

A Spring Boot REST API for core banking operations — user/account creation,
account enquiry, and email notifications — backed by MySQL.

## Features

- **Account creation** with auto-generated account numbers
- **Account enquiry** (balance and name enquiry)
- **Email notifications** on account events (Spring Mail)
- Standardised API responses (`BankResponse`) and DTOs
- Health and metrics via Spring Boot Actuator

## Tech stack

- Java + Spring Boot (Web, Data JPA, Mail, Actuator)
- MySQL
- Lombok, Maven

## Getting started

```bash
# configure the MySQL connection + mail settings in
# src/main/resources/application.properties
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

## Project structure

```
src/main/java/com/javaproject/Banking/Application/
├─ controller/   UserController (REST endpoints)
├─ service/impl/ UserService, EmailService
├─ entity/       User
├─ dto/          AccountInfo, BankResponse, UserRequest, EmailDetails
├─ repository/   UserRepository
└─ utils/        AccountUtils (account-number generation, response codes)
```
