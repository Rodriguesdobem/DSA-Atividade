# Sistema de Gerenciamento de Faltas - Escola de Musica

Projeto de TCC para controle de presencas e faltas em uma escola de musica.

## Stack

- Backend: Java 17, Spring Boot, Spring Security, JWT, JPA, Maven
- Web: React, Vite, TypeScript, React Router, Axios, TailwindCSS
- Mobile: React Native, Expo Go, AsyncStorage, Expo Notifications
- Banco: SQL Server

## Estrutura

```text
backend/        API REST Spring Boot
frontend-web/   Aplicacao web administrativa
mobile/         Aplicativo Expo para responsavel/professor
docs/           Documentacao, backlog e SQL
```

## MVP

1. Login JWT
2. Cadastro de alunos
3. Cadastro de turmas
4. Registro de faltas
5. Dashboard simples
6. Calculo automatico de percentual de faltas
7. Relatorios basicos

## Como rodar

### Backend

```bash
cd backend
mvn spring-boot:run
```

API: `http://localhost:8080/api/v1`

Swagger: `http://localhost:8080/swagger-ui.html`

Para rodar sem configurar SQL Server, use o perfil local com H2:

```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Frontend Web

```bash
cd frontend-web
npm install
npm run dev
```

### Mobile

```bash
cd mobile
npm install
npx expo start
```

Use o aplicativo Expo Go no celular.

Para celular fisico, veja [docs/setup.md](docs/setup.md), pois a URL da API precisa usar o IP do computador.

## Documentacao

- [Backlog](docs/backlog.md)
- [Modelagem](docs/modelagem.md)
- [Script SQL Server](docs/database.sql)
- [Exemplos da API](docs/api-exemplos.md)
- [Setup](docs/setup.md)
- [Divisao de tarefas](docs/divisao-tarefas.md)

## Usuarios seed sugeridos

- Admin: `admin@musica.com` / `123456`
- Professor: `professor@musica.com` / `123456`
- Responsavel: `responsavel@musica.com` / `123456`

## Padrao de commits

- `feat: descricao`
- `fix: descricao`
- `refactor: descricao`
- `docs: descricao`
- `style: descricao`
