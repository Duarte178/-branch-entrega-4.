# Mobile App – Sprint 4 (Login + Dashboard)

## Grupo
- Gabriel Duarte – RM 550185
- Arthur Barbato – RM 99535
- Pedro Almeida – RM 98609

## Stack
Expo React Native, Axios, AsyncStorage, Victory Native (gráficos), Toast.

## Setup
```bash
npm i
npx expo start
```

- Ajuste `baseURL` em `src/api.ts` para o IP do backend acessível pelo emulador/dispositivo.

## Fluxo
1. **Login** (`/auth/login`) → salva token no `AsyncStorage`.
2. **Dashboard** consome `/api/readings` e exibe **cards + gráficos** por sensor.
3. **Feedback**: Toasts para sucesso/erro.
