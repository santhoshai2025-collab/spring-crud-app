# Spring CRUD App

A REST API application built using Spring Boot, PostgreSQL, Docker and Azure Cloud services.

## Features

- Employee CRUD Operations
- Spring Data JPA
- PostgreSQL Database
- Docker Containerization
- Azure Container Registry (ACR)
- Azure Container Apps Deployment
- Spring Security
- Basic Authentication
  JWT Authentication
- Role-Based Access Control (USER / ADMIN)
- Database-backed Authentication
- Environment-specific Configuration using Spring Profiles
- Azure Container App Secrets Integration

## Technology Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- Maven
- Docker
- Azure Container Registry
- Azure Container Apps

## Project Structure

```text
src
├── controller
├── service
├── repository
├── entity
├── security
└── resources
```

## Security Implementation

### Authentication

The application uses Spring Security Basic Authentication.

Users are authenticated through the `app_user` table stored in PostgreSQL.

### Authorization

Role-based access control is implemented.

| Role | Permissions |
|--------|-------------|
| USER | Read employee data |
| ADMIN | Create, Update, Delete and Read employee data |

### User Storage

Application users are stored in the database:

```text
app_user
-------------------------------
id
username
password
role
```

## Profiles

### Local

Uses:

```text
application-local.properties
```

### Production

Uses:

```text
application-prod.properties
```

Activated using:

```text
SPRING_PROFILES_ACTIVE=prod
```

## Docker

Build image:

```bash
docker build -t crudapp:v1 .
```

Push image:

```bash
docker push <acr-name>.azurecr.io/crudapp:v1
```

## Azure Deployment

Deployment architecture:

```text
Spring Boot Application
        ↓
Docker Image
        ↓
Azure Container Registry
        ↓
Azure Container App
        ↓
Azure PostgreSQL
```

## Future Enhancements

- BCrypt Password Encryption
- JWT Authentication
- Refresh Tokens
- Microsoft Entra ID Integration
- CI/CD using GitHub Actions
- Cloud Monitoring and Alerts

## Learning Outcomes

This project helped me learn:

- Spring Boot Development
- REST API Design
- PostgreSQL Integration
- Docker Containerization
- Azure Cloud Deployment
- Spring Security
- Authentication and Authorization
- Database-backed User Management
- Role-Based Access Control (RBAC)

## Author

Santhosh