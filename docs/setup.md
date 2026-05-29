# Setup do Ambiente

## Pre-requisitos

- Java 17 ou superior
- Maven
- Node.js LTS
- SQL Server
- Expo Go instalado no celular

## Banco

1. Criar o banco `musica_faltas` no SQL Server.
2. Ajustar usuario e senha em `backend/src/main/resources/application.properties`.
3. Rodar o backend.

O backend usa `spring.jpa.hibernate.ddl-auto=update`, entao cria/atualiza tabelas automaticamente durante o desenvolvimento.

## Backend

```bash
cd backend
mvn spring-boot:run
```

## Web

```bash
cd frontend-web
npm install
npm run dev
```

## Mobile

```bash
cd mobile
npm install
npx expo start
```

No celular fisico, `localhost` aponta para o proprio celular. Para testar com Expo Go, troque a URL em `mobile/src/services/api.ts` pelo IP do computador na rede, por exemplo:

```ts
baseURL: 'http://192.168.0.10:8080/api/v1'
```

