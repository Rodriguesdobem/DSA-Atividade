CREATE TABLE usuarios (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    role VARCHAR(30) NOT NULL,
    ativo BIT NOT NULL DEFAULT 1,
    CONSTRAINT ck_usuarios_role CHECK (role IN ('ADMIN', 'PROFESSOR', 'RESPONSAVEL'))
);

CREATE TABLE instrumentos (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE professores (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    usuario_id BIGINT NOT NULL UNIQUE,
    telefone VARCHAR(20),
    CONSTRAINT fk_professores_usuarios FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE responsaveis (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    usuario_id BIGINT NOT NULL UNIQUE,
    telefone VARCHAR(20),
    CONSTRAINT fk_responsaveis_usuarios FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE alunos (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    data_nascimento DATE,
    responsavel_id BIGINT,
    ativo BIT NOT NULL DEFAULT 1,
    CONSTRAINT fk_alunos_responsaveis FOREIGN KEY (responsavel_id) REFERENCES responsaveis(id)
);

CREATE TABLE turmas (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    instrumento_id BIGINT NOT NULL,
    professor_id BIGINT NOT NULL,
    total_aulas_previstas INT NOT NULL DEFAULT 40,
    CONSTRAINT fk_turmas_instrumentos FOREIGN KEY (instrumento_id) REFERENCES instrumentos(id),
    CONSTRAINT fk_turmas_professores FOREIGN KEY (professor_id) REFERENCES professores(id)
);

CREATE TABLE turma_alunos (
    turma_id BIGINT NOT NULL,
    aluno_id BIGINT NOT NULL,
    PRIMARY KEY (turma_id, aluno_id),
    CONSTRAINT fk_turma_alunos_turma FOREIGN KEY (turma_id) REFERENCES turmas(id),
    CONSTRAINT fk_turma_alunos_aluno FOREIGN KEY (aluno_id) REFERENCES alunos(id)
);

CREATE TABLE faltas (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    aluno_id BIGINT NOT NULL,
    turma_id BIGINT NOT NULL,
    professor_id BIGINT NOT NULL,
    data_aula DATE NOT NULL,
    observacao VARCHAR(255),
    CONSTRAINT fk_faltas_alunos FOREIGN KEY (aluno_id) REFERENCES alunos(id),
    CONSTRAINT fk_faltas_turmas FOREIGN KEY (turma_id) REFERENCES turmas(id),
    CONSTRAINT fk_faltas_professores FOREIGN KEY (professor_id) REFERENCES professores(id),
    CONSTRAINT uq_falta_aluno_turma_data UNIQUE (aluno_id, turma_id, data_aula)
);

CREATE INDEX idx_faltas_turma ON faltas(turma_id);
CREATE INDEX idx_faltas_aluno ON faltas(aluno_id);
CREATE INDEX idx_turmas_professor ON turmas(professor_id);

INSERT INTO instrumentos (nome) VALUES ('Violao'), ('Piano'), ('Bateria'), ('Canto');
