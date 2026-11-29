-- ============================================
-- SGA - Sistema de Gestao Academica
-- 01 - Criacao do banco e das tabelas
-- ============================================

DROP SCHEMA IF EXISTS sga;
CREATE SCHEMA sga;
USE sga;

CREATE TABLE curso (
    id_curso INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    carga_horaria_total INT NOT NULL CHECK (carga_horaria_total > 0),
    turno VARCHAR(10) NOT NULL DEFAULT 'Noturno'
        CHECK (turno IN ('Matutino', 'Vespertino', 'Noturno'))
);

CREATE TABLE disciplina (
    id_disciplina INT AUTO_INCREMENT PRIMARY KEY,
    id_curso INT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    carga_horaria INT NOT NULL CHECK (carga_horaria > 0),
    periodo INT NOT NULL DEFAULT 1,
    FOREIGN KEY (id_curso) REFERENCES curso(id_curso)
);

-- autorrelacionamento: uma disciplina pode exigir outra
CREATE TABLE pre_requisito (
    id_disciplina INT NOT NULL,
    id_disciplina_requisito INT NOT NULL,
    PRIMARY KEY (id_disciplina, id_disciplina_requisito),
    FOREIGN KEY (id_disciplina) REFERENCES disciplina(id_disciplina),
    FOREIGN KEY (id_disciplina_requisito) REFERENCES disciplina(id_disciplina)
);

CREATE TABLE professor (
    id_professor INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    titulacao VARCHAR(20) NOT NULL DEFAULT 'Especialista'
        CHECK (titulacao IN ('Graduado', 'Especialista', 'Mestre', 'Doutor')),
    data_admissao DATE NOT NULL
);

CREATE TABLE aluno (
    id_aluno INT AUTO_INCREMENT PRIMARY KEY,
    ra VARCHAR(20) NOT NULL UNIQUE,
    nome VARCHAR(100) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    data_nascimento DATE NOT NULL,
    id_curso INT NOT NULL,
    status VARCHAR(10) NOT NULL DEFAULT 'Ativo'
        CHECK (status IN ('Ativo', 'Trancado', 'Formado')),
    FOREIGN KEY (id_curso) REFERENCES curso(id_curso)
);

CREATE TABLE turma (
    id_turma INT AUTO_INCREMENT PRIMARY KEY,
    id_disciplina INT NOT NULL,
    id_professor INT NOT NULL,
    semestre CHAR(6) NOT NULL,          -- formato 2026.2
    vagas INT NOT NULL DEFAULT 40 CHECK (vagas > 0),
    total_aulas INT NOT NULL DEFAULT 40 CHECK (total_aulas > 0),
    FOREIGN KEY (id_disciplina) REFERENCES disciplina(id_disciplina),
    FOREIGN KEY (id_professor) REFERENCES professor(id_professor)
);

CREATE TABLE matricula (
    id_matricula INT AUTO_INCREMENT PRIMARY KEY,
    id_aluno INT NOT NULL,
    id_turma INT NOT NULL,
    data_matricula DATE NOT NULL DEFAULT (CURRENT_DATE),
    n1 DECIMAL(4,2) CHECK (n1 BETWEEN 0 AND 10),
    n2 DECIMAL(4,2) CHECK (n2 BETWEEN 0 AND 10),
    exame DECIMAL(4,2) CHECK (exame BETWEEN 0 AND 10),
    faltas INT NOT NULL DEFAULT 0 CHECK (faltas >= 0),
    media_final DECIMAL(4,2),
    situacao VARCHAR(25) NOT NULL DEFAULT 'Cursando',
    UNIQUE (id_aluno, id_turma),        -- o aluno nao pode se matricular 2x na mesma turma
    FOREIGN KEY (id_aluno) REFERENCES aluno(id_aluno),
    FOREIGN KEY (id_turma) REFERENCES turma(id_turma)
);

-- historico de alteracao de notas (preenchido pela trigger)
CREATE TABLE log_nota (
    id_log INT AUTO_INCREMENT PRIMARY KEY,
    id_matricula INT NOT NULL,
    campo VARCHAR(10) NOT NULL,         -- n1, n2 ou exame
    valor_anterior DECIMAL(4,2),
    valor_novo DECIMAL(4,2),
    data_alteracao DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_matricula) REFERENCES matricula(id_matricula)
);

-- indices nas colunas mais buscadas
CREATE INDEX idx_aluno_nome ON aluno(nome);
CREATE INDEX idx_turma_semestre ON turma(semestre);
