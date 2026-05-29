# Exemplos da API

Base URL:

```text
http://localhost:8080/api/v1
```

## Login

`POST /auth/login`

```json
{
  "email": "admin@musica.com",
  "senha": "123456"
}
```

Resposta:

```json
{
  "token": "jwt-gerado",
  "nome": "Administrador",
  "role": "ADMIN"
}
```

## Criar aluno

`POST /alunos`

```json
{
  "nome": "Ana Silva",
  "dataNascimento": "2010-05-12"
}
```

## Criar turma

`POST /turmas`

```json
{
  "nome": "Violao Iniciante",
  "instrumentoId": 1,
  "professorId": 1,
  "alunoIds": [1, 2, 3],
  "totalAulasPrevistas": 40
}
```

## Registrar falta

`POST /faltas`

```json
{
  "alunoId": 1,
  "turmaId": 1,
  "professorId": 1,
  "dataAula": "2026-05-29",
  "observacao": "Nao compareceu"
}
```

## Dashboard por turma

`GET /dashboard/turmas/1/faltas`

```json
[
  {
    "alunoId": 1,
    "aluno": "Ana Silva",
    "turmaId": 1,
    "turma": "Violao Iniciante",
    "totalFaltas": 10,
    "totalAulasPrevistas": 40,
    "percentualFaltas": 25.0,
    "emRisco": true
  }
]
```

