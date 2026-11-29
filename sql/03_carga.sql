-- ============================================
-- SGA - 03 - Carga de dados
-- 3 cursos, 8 disciplinas, 5 professores, 20 alunos, 6 turmas e 35 matrículas
-- (CPFs fictícios, mas com dígito verificador válido)
-- ============================================
USE sga;

-- CURSOS
INSERT INTO curso (id_curso, nome, carga_horaria_total, turno) VALUES
 (1, 'Análise e Desenvolvimento de Sistemas', 2400, 'Noturno'),
 (2, 'Sistemas de Informação',                3000, 'Noturno'),
 (3, 'Engenharia de Software',                3200, 'Matutino');

-- DISCIPLINAS
INSERT INTO disciplina (id_disciplina, id_curso, nome, carga_horaria, periodo) VALUES
 (1, 1, 'Algoritmos e Lógica de Programação', 80, 1),
 (2, 1, 'Programação Orientada a Objetos',    80, 2),
 (3, 1, 'Banco de Dados I',                   80, 2),
 (4, 1, 'Banco de Dados II',                  80, 3),
 (5, 2, 'Fundamentos de Sistemas de Informação', 60, 1),
 (6, 2, 'Engenharia de Requisitos',           60, 2),
 (7, 3, 'Cálculo I',                          80, 1),
 (8, 3, 'Introdução à Programação',           80, 1);

-- PRÉ-REQUISITOS: POO exige Algoritmos, BD II exige BD I, Eng. de Requisitos exige Fundamentos de SI
INSERT INTO pre_requisito (id_disciplina, id_disciplina_requisito) VALUES
 (2, 1),
 (4, 3),
 (6, 5);

-- PROFESSORES
INSERT INTO professor (id_professor, nome, cpf, email, titulacao, data_admissao) VALUES
 (1, 'Carlos Henrique Moreira', '10433218100', 'carlos.moreira@fastech.edu.br', 'Doutor',       '2015-02-10'),
 (2, 'Fernanda Lopes Ribeiro',  '96001338914', 'fernanda.ribeiro@fastech.edu.br', 'Mestre',     '2017-08-01'),
 (3, 'Ricardo Alves Pereira',   '08386379499', 'ricardo.pereira@fastech.edu.br', 'Mestre',      '2019-02-15'),
 (4, 'Juliana Martins Costa',   '02654235114', 'juliana.costa@fastech.edu.br',   'Especialista','2021-03-01'),
 (5, 'Marcos Vinícius Teixeira','16155940789', 'marcos.teixeira@fastech.edu.br', 'Doutor',      '2012-07-20');

-- ALUNOS (o 19 está Trancado e o 20 está Formado)
INSERT INTO aluno (id_aluno, ra, nome, cpf, email, data_nascimento, id_curso, status) VALUES
 ( 1, '2026001', 'Ana Beatriz Souza',      '81618495950', 'ana.souza@aluno.fastech.edu.br',       '2004-03-12', 1, 'Ativo'),
 ( 2, '2026002', 'Bruno Carvalho Lima',    '31034131656', 'bruno.lima@aluno.fastech.edu.br',      '2003-07-25', 1, 'Ativo'),
 ( 3, '2026003', 'Camila Ferreira Rocha',  '47525534144', 'camila.rocha@aluno.fastech.edu.br',    '2005-01-08', 1, 'Ativo'),
 ( 4, '2026004', 'Diego Santos Almeida',   '92832764851', 'diego.almeida@aluno.fastech.edu.br',   '2002-11-30', 1, 'Ativo'),
 ( 5, '2026005', 'Eduarda Gomes Pinto',    '35030564160', 'eduarda.pinto@aluno.fastech.edu.br',   '2004-05-17', 1, 'Ativo'),
 ( 6, '2026006', 'Felipe Araújo Nunes',    '39537672409', 'felipe.nunes@aluno.fastech.edu.br',    '2003-09-02', 1, 'Ativo'),
 ( 7, '2026007', 'Gabriela Dias Monteiro', '23884969692', 'gabriela.monteiro@aluno.fastech.edu.br','2004-12-21', 1, 'Ativo'),
 ( 8, '2026008', 'Henrique Batista Cruz',  '53287101269', 'henrique.cruz@aluno.fastech.edu.br',   '2001-04-14', 1, 'Ativo'),
 ( 9, '2026009', 'Isabela Correia Melo',   '26916697857', 'isabela.melo@aluno.fastech.edu.br',    '2005-06-09', 1, 'Ativo'),
 (10, '2026010', 'João Pedro Barbosa',     '48018451427', 'joao.barbosa@aluno.fastech.edu.br',    '2003-02-27', 1, 'Ativo'),
 (11, '2026011', 'Larissa Mendes Freitas', '62704828105', 'larissa.freitas@aluno.fastech.edu.br', '2004-08-19', 1, 'Ativo'),
 (12, '2026012', 'Mateus Oliveira Ramos',  '48932528870', 'mateus.ramos@aluno.fastech.edu.br',    '2002-10-05', 1, 'Ativo'),
 (13, '2026013', 'Natália Cardoso Vieira', '09570154373', 'natalia.vieira@aluno.fastech.edu.br',  '2005-03-30', 2, 'Ativo'),
 (14, '2026014', 'Otávio Rezende Castro',  '03911718284', 'otavio.castro@aluno.fastech.edu.br',   '2003-12-11', 2, 'Ativo'),
 (15, '2026015', 'Paula Fernandes Moura',  '27824896315', 'paula.moura@aluno.fastech.edu.br',     '2004-07-07', 2, 'Ativo'),
 (16, '2026016', 'Rafael Tavares Duarte',  '83465787170', 'rafael.duarte@aluno.fastech.edu.br',   '2002-01-23', 2, 'Ativo'),
 (17, '2026017', 'Sofia Azevedo Lacerda',  '33150983959', 'sofia.lacerda@aluno.fastech.edu.br',   '2005-09-15', 3, 'Ativo'),
 (18, '2026018', 'Thiago Moraes Siqueira', '30103105107', 'thiago.siqueira@aluno.fastech.edu.br', '2004-04-03', 3, 'Ativo'),
 (19, '2026019', 'Valéria Prado Antunes',  '83473829994', 'valeria.antunes@aluno.fastech.edu.br', '2003-06-28', 3, 'Trancado'),
 (20, '2025020', 'William Rocha Fontes',   '73763116532', 'william.fontes@aluno.fastech.edu.br',  '2000-10-10', 3, 'Formado');

-- TURMAS
INSERT INTO turma (id_turma, id_disciplina, id_professor, semestre, vagas, total_aulas) VALUES
 (1, 1, 1, '2026.1', 30, 40),   -- Algoritmos
 (2, 3, 2, '2026.1', 30, 40),   -- Banco de Dados I
 (3, 2, 3, '2026.2', 30, 40),   -- POO (pré-requisito: Algoritmos)
 (4, 4, 2, '2026.2',  5, 40),   -- Banco de Dados II (pré: BD I) - 5 vagas, vai ficar LOTADA
 (5, 5, 4, '2026.2', 30, 40),   -- Fundamentos de SI
 (6, 7, 5, '2026.2', 30, 40);   -- Cálculo I

-- MATRÍCULAS
-- O id_matricula é gerado em sequência (1, 2, 3...) na ordem dos inserts abaixo.

-- Semestre 2026.1 - turma 1 (Algoritmos): matrículas 1 a 10
INSERT INTO matricula (id_aluno, id_turma, data_matricula) VALUES
 (1, 1, '2026-02-05'), (2, 1, '2026-02-05'), (3, 1, '2026-02-05'), (4, 1, '2026-02-05'), (5, 1, '2026-02-05'),
 (6, 1, '2026-02-05'), (7, 1, '2026-02-05'), (8, 1, '2026-02-05'), (9, 1, '2026-02-05'), (10, 1, '2026-02-05');

-- Semestre 2026.1 - turma 2 (Banco de Dados I): matrículas 11 a 18
INSERT INTO matricula (id_aluno, id_turma, data_matricula) VALUES
 (1, 2, '2026-02-05'), (2, 2, '2026-02-05'), (3, 2, '2026-02-05'), (4, 2, '2026-02-05'),
 (5, 2, '2026-02-05'), (6, 2, '2026-02-05'), (7, 2, '2026-02-05'), (8, 2, '2026-02-05');

-- Semestre 2026.2 - turma 3 (POO): matrículas 19 a 24
INSERT INTO matricula (id_aluno, id_turma) VALUES
 (1, 3), (2, 3), (3, 3), (4, 3), (7, 3), (9, 3);

-- Semestre 2026.2 - turma 4 (BD II, 5 vagas): matrículas 25 a 29 -> turma lotada
INSERT INTO matricula (id_aluno, id_turma) VALUES
 (1, 4), (2, 4), (3, 4), (4, 4), (6, 4);

-- Semestre 2026.2 - turma 5 (Fundamentos de SI): matrículas 30 a 33
INSERT INTO matricula (id_aluno, id_turma) VALUES
 (13, 5), (14, 5), (15, 5), (16, 5);

-- Semestre 2026.2 - turma 6 (Cálculo I): matrículas 34 e 35
INSERT INTO matricula (id_aluno, id_turma) VALUES
 (17, 6), (18, 6);


-- NOTAS
-- A trigger trg_atualiza_situacao calcula média final e situação sozinha.

-- Turma 1 - Algoritmos (40 aulas)
UPDATE matricula SET n1 = 8.0, n2 = 9.0,  faltas = 2  WHERE id_matricula = 1;              -- 8,50 Aprovado
UPDATE matricula SET n1 = 7.0, n2 = 7.5,  faltas = 4  WHERE id_matricula = 2;              -- 7,25 Aprovado
UPDATE matricula SET n1 = 9.0, n2 = 10.0, faltas = 0  WHERE id_matricula = 3;              -- 9,50 Aprovado
UPDATE matricula SET n1 = 5.0, n2 = 6.0,  faltas = 3, exame = 6.0 WHERE id_matricula = 4;  -- 5,50 + exame 6 = 5,75 Aprovado
UPDATE matricula SET n1 = 3.0, n2 = 4.0,  faltas = 5  WHERE id_matricula = 5;              -- 3,50 Reprovado por nota
UPDATE matricula SET n1 = 6.0, n2 = 7.0,  faltas = 2, exame = 3.0 WHERE id_matricula = 6;  -- 6,50 + exame 3 = 4,75 Reprovado
UPDATE matricula SET n1 = 8.0, n2 = 7.0,  faltas = 6  WHERE id_matricula = 7;              -- 7,50 Aprovado
UPDATE matricula SET n1 = 9.0, n2 = 8.0,  faltas = 12 WHERE id_matricula = 8;              -- 70% de frequência: Reprovado por falta
UPDATE matricula SET n1 = 7.0, n2 = 8.0,  faltas = 1  WHERE id_matricula = 9;              -- 7,50 Aprovado
UPDATE matricula SET n1 = 4.0, n2 = 5.0,  faltas = 2, exame = 7.0 WHERE id_matricula = 10; -- 4,50 + exame 7 = 5,75 Aprovado

-- Turma 2 - Banco de Dados I
UPDATE matricula SET n1 = 9.0, n2 = 9.0, faltas = 0 WHERE id_matricula = 11;              -- 9,00 Aprovado
UPDATE matricula SET n1 = 6.0, n2 = 5.0, faltas = 3, exame = 5.0 WHERE id_matricula = 12; -- 5,50 + exame 5 = 5,25 Aprovado
UPDATE matricula SET n1 = 8.0, n2 = 8.0, faltas = 2 WHERE id_matricula = 13;              -- 8,00 Aprovado
UPDATE matricula SET n1 = 7.0, n2 = 7.0, faltas = 4 WHERE id_matricula = 14;              -- 7,00 Aprovado
UPDATE matricula SET n1 = 2.0, n2 = 3.0, faltas = 5 WHERE id_matricula = 15;              -- 2,50 Reprovado por nota
UPDATE matricula SET n1 = 9.0, n2 = 7.0, faltas = 1 WHERE id_matricula = 16;              -- 8,00 Aprovado
UPDATE matricula SET n1 = 7.5, n2 = 8.0, faltas = 0 WHERE id_matricula = 17;              -- 7,75 Aprovado
UPDATE matricula SET n1 = 5.0, n2 = 4.0, faltas = 8, exame = 2.0 WHERE id_matricula = 18; -- 4,50 + exame 2 = 3,25 Reprovado

-- Semestre 2026.2 (em andamento, algumas notas ainda faltam)
UPDATE matricula SET n1 = 8.0,  n2 = 7.0, faltas = 1 WHERE id_matricula = 19;  -- Aprovado
UPDATE matricula SET n1 = 5.0,  n2 = 6.0, faltas = 2 WHERE id_matricula = 20;  -- Em exame
UPDATE matricula SET n1 = 3.0,  n2 = 2.0, faltas = 4 WHERE id_matricula = 21;  -- Reprovado por nota
UPDATE matricula SET n1 = 9.0,  n2 = 9.0, faltas = 0 WHERE id_matricula = 23;  -- Aprovado
UPDATE matricula SET n1 = 10.0, n2 = 8.0, faltas = 3 WHERE id_matricula = 24;  -- Aprovado
UPDATE matricula SET n1 = 8.0,  n2 = 8.0, faltas = 2 WHERE id_matricula = 30;  -- Aprovado
UPDATE matricula SET n1 = 4.0,  n2 = 5.0, faltas = 3 WHERE id_matricula = 31;  -- Em exame
UPDATE matricula SET n1 = 1.0,  n2 = 2.0, faltas = 6 WHERE id_matricula = 32;  -- Reprovado por nota
UPDATE matricula SET n1 = 6.0,  n2 = 9.0, faltas = 4 WHERE id_matricula = 34;  -- Aprovado
-- matrículas 22, 25 a 29, 33 e 35 ficam sem nota (Cursando)

-- a carga gerou registros no log de notas; limpamos para começar vazio
DELETE FROM log_nota WHERE id_log > 0;

-- conferência
SELECT * FROM vw_boletim;
