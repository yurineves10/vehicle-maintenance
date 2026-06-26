# 🚗 Vehicle Maintenance Control System

Sistema de controle de manutenção de veículos desenvolvido com **Java 21** e **Spring Boot 3.4.1**.

## 📋 Sobre o Projeto

API REST para gerenciamento de manutenções de veículos, permitindo o cadastro de veículos, controle de revisões, autenticação segura com JWT e geração automática de alertas para manutenções vencidas.

## 🚀 Tecnologias Utilizadas

* Java 21
* Spring Boot 3.4.1
* Spring Security + JWT
* PostgreSQL 16
* Redis 7
* Spring Data JPA + Hibernate
* Spring Scheduler
* Docker + Docker Compose
* Swagger/OpenAPI
* Gradle
* Lombok

## ✨ Funcionalidades

* ✅ Cadastro e autenticação de usuários com JWT
* ✅ CRUD completo de veículos
* ✅ CRUD completo de manutenções
* ✅ Cache Redis nos endpoints de listagem (TTL de 10 minutos)
* ✅ Scheduler que verifica manutenções vencidas a cada 60 segundos
* ✅ Geração automática de alertas (DATE_DUE e OVERDUE)
* ✅ Documentação completa da API com Swagger

## 🏗️ Arquitetura

```text
src/
├── config/
├── controller/
├── dto/
├── entity/
├── repository/
├── scheduler/
├── security/
└── service/
```

## 🐳 Executando com Docker

```bash
git clone https://github.com/yurineves10/vehicle-maintenance.git
cd vehicle-maintenance

docker compose up -d

./gradlew bootRun
```

## 📄 Documentação

Swagger UI:

http://localhost:8080/swagger-ui/index.html

## 🔐 Autenticação

Todos os endpoints, exceto `/api/auth/**`, exigem autenticação via JWT.

### Registro

```http
POST /api/auth/register
```

### Login

```http
POST /api/auth/login
```

Após o login:

```text
Authorization: Bearer <token>
```

## 📡 Principais Endpoints

### Veículos

* POST /api/vehicles
* GET /api/vehicles
* GET /api/vehicles/{id}
* PUT /api/vehicles/{id}
* DELETE /api/vehicles/{id}

### Manutenções

* POST /api/maintenances
* GET /api/maintenances
* GET /api/maintenances/{id}
* GET /api/maintenances/vehicle/{id}
* PUT /api/maintenances/{id}
* DELETE /api/maintenances/{id}

### Alertas

* GET /api/alerts
* GET /api/alerts/unread
* PUT /api/alerts/{id}/read

## 🔄 Scheduler de Alertas

O sistema verifica automaticamente:

* DATE_DUE → manutenção vencendo nos próximos 7 dias.
* OVERDUE → manutenção já vencida.

## 🐳 Docker Compose

```yaml
services:
  postgres:
    image: postgres:16
    ports:
      - "5433:5432"

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"
```

⚠️ O PostgreSQL roda na porta **5433** para evitar conflitos com instalações locais.

## 📸 Screenshots

* Swagger UI
* Login JWT
* Endpoint de Alertas
* Containers Docker em execução

## 👨‍💻 Autor

**Yuri Neves**

GitHub: https://github.com/yurineves10

LinkedIn: https://www.linkedin.com/in/yuri-neves-74a3523ba/
