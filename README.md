# Simple Client API

A simple REST API built with **Spring Boot** to manage clients and their contacts.  
This project allows you to create clients, add contacts, and list clients and their contacts.

---

## Features

- Create clients
- List all clients
- Add contacts to a client
- List contacts by client

---

## Technologies

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Jakarta Bean Validation
- Lombok

---

## Database Setup (PostgreSQL)

Make sure PostgreSQL is installed and running on your machine.  
You can also define the database properties in application.properties.

## API Endpoints

#### Create Client

**POST** /clientes`
**Request Body:**
```json
{
  "nome": "John Doe",
  "contacts": []
}
```

#### List All Client

**GET** /clientes`

#### List Contacts by Client

**GET** /clientes/{clientId}/contatos

#### Create Contact

**POST** /contacts`
**Request Body:**
```json
{
  "telefone": "999999999",
  "email": "contact@email.com",
  "clientId": 1
}
```
