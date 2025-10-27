# Sprint 4 – Escalabilidade e Experiência Completa (Pacote de Entrega)

**Grupo:** Gabriel Duarte (RM 550185), Arthur Barbato (RM 99535), Pedro Almeida (RM 98609)

## Conteúdo
- `backend/` – Spring Boot + PostgreSQL + JWT + Flyway
- `frontend/` – Expo React Native (login, dashboard, toasts)
- `documentacao/Sprint4_FIAP_GS.pdf` – PDF com descrição, arquitetura e cronograma

## Branch sugerida
```bash
git checkout -b entrega-4
git add .
git commit -m "Sprint 4: backend + frontend + documentação"
git push origin entrega-4
```

## Passos rápidos
1. Subir DB: `docker compose up -d` (na pasta `backend/`)
2. Rodar backend (perfil dev): `mvn spring-boot:run -Dspring-boot.run.profiles=dev`
3. Editar `frontend/src/api.ts` com IP do backend; `npm i` e `npx expo start`
