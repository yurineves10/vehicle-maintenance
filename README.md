# 🚗 Vehicle Maintenance Control System

Sistema de controle de manutenção de veículos desenvolvido com Java 21 + Spring Boot 3.4.1.

## 📋 Sobre o Projeto

API REST para gerenciamento de manutenções de veículos, com autenticação JWT, cache Redis e alertas automáticos para manutenções vencidas.

## 🚀 Stack Tecnológica

- **Java 21** + **Spring Boot 3.4.1**
- **Spring Security** + **JWT** (autenticação stateless)
- **PostgreSQL 16** (banco de dados)
- **Redis 7** (cache)
- **Spring Scheduler** (alertas automáticos)
- **Hibernate** + **Spring Data JPA**
- **Swagger/OpenAPI** (documentação)
- **Docker** + **Docker Compose**
- **Gradle**
- **Lombok**

## ✨ Funcionalidades

- ✅ Cadastro e autenticação de usuários com JWT
- ✅ CRUD completo de veículos
- ✅ CRUD completo de manutenções
- ✅ Cache Redis nos endpoints de listagem (TTL 10 minutos)
- ✅ Scheduler que verifica manutenções vencidas a cada 60 segundos
- ✅ Geração automática de alertas (DATE_DUE, OVERDUE)
- ✅ API documentada com Swagger UI

## 🏗️ Arquitetura
src/

├── config/          # Configurações (Security, Redis)

├── controller/      # Endpoints REST

├── dto/             # Data Transfer Objects

├── entity/          # Entidades JPA

├── repository/      # Repositórios Spring Data

├── scheduler/       # Scheduler de alertas

├── security/        # JWT Filter e Service

└── service/         # Regras de negócio

## ⚙️ Pré-requisitos

- Java 21
- Docker e Docker Compose

## 🐳 Como Rodar

**1. Clone o repositório:**
```bash
git clone https://github.com/yurineves10/vehicle-maintenance.git
cd vehicle-maintenance
```

**2. Suba os containers:**
```bash
docker compose up -d
```

**3. Crie as tabelas no banco:**
```bash
docker exec vehicle_postgres psql -U postgres -d vehicle_maintenance -c "
CREATE TABLE IF NOT EXISTS users (id BIGSERIAL PRIMARY KEY, name VARCHAR(255) NOT NULL, email VARCHAR(255) NOT NULL UNIQUE, password VARCHAR(255) NOT NULL, role VARCHAR(50) NOT NULL, created_at TIMESTAMP NOT NULL);
CREATE TABLE IF NOT EXISTS vehicles (id BIGSERIAL PRIMARY KEY, plate VARCHAR(20) NOT NULL UNIQUE, brand VARCHAR(100) NOT NULL, model VARCHAR(100) NOT NULL, year INTEGER NOT NULL, current_mileage INTEGER, created_at TIMESTAMP NOT NULL, user_id BIGINT);
CREATE TABLE IF NOT EXISTS maintenances (id BIGSERIAL PRIMARY KEY, type VARCHAR(100) NOT NULL, description TEXT, performed_at DATE NOT NULL, next_due_date DATE, next_due_mileage INTEGER, cost NUMERIC(10,2), mileage_at_service INTEGER, status VARCHAR(50) NOT NULL, created_at TIMESTAMP NOT NULL, vehicle_id BIGINT);
CREATE TABLE IF NOT EXISTS alerts (id BIGSERIAL PRIMARY KEY, type VARCHAR(50) NOT NULL, message VARCHAR(255) NOT NULL, is_read BOOLEAN NOT NULL DEFAULT false, created_at TIMESTAMP NOT NULL, maintenance_id BIGINT);"
```

**4. Rode a aplicação:**
```bash
./gradlew bootRun
```

**5. Acesse o Swagger:**
http://localhost:8080/swagger-ui/index.html

## 🔐 Autenticação

Todos os endpoints (exceto `/api/auth/**`) exigem token JWT.

**Registro:**
```http
POST /api/auth/register
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@email.com",
  "password": "123456"
}
```

**Login:**
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "joao@email.com",
  "password": "123456"
}
```

Use o token retornado no header das requisições:
Authorization: Bearer <token>

## 📡 Endpoints

### Autenticação
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/auth/register` | Cadastrar usuário |
| POST | `/api/auth/login` | Login |

### Veículos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/vehicles` | Criar veículo |
| GET | `/api/vehicles` | Listar todos (com cache) |
| GET | `/api/vehicles/{id}` | Buscar por ID |
| PUT | `/api/vehicles/{id}` | Atualizar |
| DELETE | `/api/vehicles/{id}` | Deletar |

### Manutenções
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/maintenances` | Criar manutenção |
| GET | `/api/maintenances` | Listar todas |
| GET | `/api/maintenances/{id}` | Buscar por ID |
| GET | `/api/maintenances/vehicle/{id}` | Listar por veículo |
| PUT | `/api/maintenances/{id}` | Atualizar |
| DELETE | `/api/maintenances/{id}` | Deletar |

### Alertas
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/alerts` | Listar todos |
| GET | `/api/alerts/unread` | Listar não lidos |
| PUT | `/api/alerts/{id}/read` | Marcar como lido |

## 🔄 Scheduler de Alertas

O sistema verifica automaticamente a cada **60 segundos** se há manutenções:
- **DATE_DUE**: vencendo nos próximos 7 dias
- **OVERDUE**: já vencidas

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

> ⚠️ O PostgreSQL roda na porta **5433** para evitar conflito com instalações locais.

## 👤 Autor

**Yuri Neves**  
[GitHub](https://github.com/yurineves10)