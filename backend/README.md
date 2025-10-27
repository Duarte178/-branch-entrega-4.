# Backend – Sprint 4 (Escalabilidade e Segurança)

## Grupo
- Gabriel Duarte – RM 550185
- Arthur Barbato – RM 99535
- Pedro Almeida – RM 98609

## Stack
Spring Boot 3, PostgreSQL, JPA/Hibernate, Flyway, JWT.

## Pré-requisitos
- Docker + Docker Compose
- JDK 17+
- Maven

## Subir banco
```bash
docker compose up -d
```

## Rodar (dev)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Autenticação
- `POST /auth/login` → `{ "username":"admin","password":"admin" }`
- Header: `Authorization: Bearer <token>`

## Endpoints principais
- `GET /api/readings?sensorId=TEMP&limit=100`
- `POST /api/readings`

## Migrações
- Flyway em `db/migration` (V1 schema; seeds via `DevSeeder`).

