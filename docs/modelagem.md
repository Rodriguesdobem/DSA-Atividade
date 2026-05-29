# Modelagem Inicial

## Entidades

- Usuario: dados de login e perfil de acesso.
- Role: permissao do usuario no sistema, representada por ADMIN, PROFESSOR ou RESPONSAVEL.
- Professor: usuario que registra faltas nas suas turmas.
- Responsavel: usuario que consulta faltas do aluno vinculado.
- Aluno: estudante da escola de musica.
- Instrumento: instrumento estudado na turma.
- Turma: grupo de alunos, professor e instrumento.
- Falta: registro de ausencia em uma aula/data.

## Relacionamentos

- Um usuario possui uma role.
- Um professor esta ligado a um usuario.
- Um responsavel esta ligado a um usuario.
- Um responsavel pode possuir varios alunos.
- Uma turma possui um instrumento e um professor.
- Uma turma possui varios alunos.
- Uma falta pertence a um aluno, uma turma, uma data e um professor.

## Regra dos 25%

O percentual de faltas e calculado assim:

```text
percentual = quantidadeDeFaltas / totalAulasPrevistas * 100
```

Quando o percentual for maior ou igual a 25%, o aluno deve aparecer em destaque no dashboard.
