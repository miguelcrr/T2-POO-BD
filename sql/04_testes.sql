-- ============================================
-- SGA - 04 - Roteiro de testes
-- Rodar depois do 01, 02 e 03.
--
-- IMPORTANTE: execute UM comando por vez (cursor na linha + Ctrl+Enter).
-- Os testes que "devem falhar" param o script se você rodar tudo de uma vez.
-- Este script altera dados. Para voltar ao início, rode 01, 02 e 03 de novo.
-- ============================================
USE sga;


-- [1] Matricular aluno em turma lotada -> DEVE FALHAR
-- A turma 4 (BD II) tem 5 vagas e 5 matriculados.
SELECT * FROM vw_turmas_lotacao WHERE id_turma = 4;
CALL sp_matricular_aluno(7, 4);
-- esperado: Turma sem vagas disponíveis.


-- [2] Matricular aluno sem pré-requisito -> DEVE FALHAR
-- A aluna 5 reprovou em Algoritmos e tenta POO (turma 3).
CALL sp_matricular_aluno(5, 3);
-- esperado: Aluno não foi aprovado nos pré-requisitos da disciplina.


-- [3] Matricular aluno trancado -> DEVE FALHAR
-- A aluna 19 está com status Trancado.
CALL sp_matricular_aluno(19, 6);
-- esperado: Aluno trancado ou formado não pode se matricular.

-- (matrícula que dá certo: o aluno 10 passou em Algoritmos)
CALL sp_matricular_aluno(10, 3);
SELECT * FROM vw_boletim WHERE id_aluno = 10;


-- [4] Lançar nota 11 -> DEVE FALHAR (CHECK)
UPDATE matricula SET n1 = 11 WHERE id_matricula = 35;
-- esperado: Check constraint ... is violated.

CALL sp_lancar_notas(35, 11, 5, 0);
-- esperado: As notas devem estar entre 0 e 10.


-- [5] Notas que levam a exame e depois o exame
-- Matrícula 33 (aluno 16 em Fundamentos de SI): 6 e 5 -> média 5,50 -> Em exame
CALL sp_lancar_notas(33, 6, 5, 2);
SELECT n1, n2, exame, media_final, situacao FROM matricula WHERE id_matricula = 33;
-- esperado: 5.50 / Em exame

-- exame 6 -> (5,50 + 6) / 2 = 5,75 -> Aprovado
CALL sp_lancar_exame(33, 6);
SELECT n1, n2, exame, media_final, situacao FROM matricula WHERE id_matricula = 33;
-- esperado: 5.75 / Aprovado


-- [6] Aluno com nota 9 e 30% de faltas -> "Reprovado por falta"
-- Matrícula 35 (aluno 18 em Cálculo I): 12 faltas em 40 aulas = 30%
CALL sp_lancar_notas(35, 9, 9, 12);
SELECT n1, n2, faltas, fn_frequencia(35) AS frequencia, situacao FROM matricula WHERE id_matricula = 35;
-- esperado: frequência 70.00 / Reprovado por falta


-- [7] Alterar uma nota -> aparece no log_nota
-- Matrícula 19 (aluno 1 em POO): N2 muda de 7 para 9
CALL sp_lancar_notas(19, 8, 9, 1);
SELECT * FROM log_nota WHERE id_matricula = 19;
-- esperado: uma linha com campo n2, valor_anterior 7.00 e valor_novo 9.00


-- [8] Consultar as três views e conferir com o cálculo manual
SELECT * FROM vw_boletim;
SELECT * FROM vw_turmas_lotacao;
SELECT * FROM vw_desempenho_turma;

-- Conferência da turma 1 (Algoritmos):
-- médias: 8,50 + 7,25 + 9,50 + 5,75 + 3,50 + 4,75 + 7,50 + 8,50 + 7,50 + 5,75 = 68,50
-- média da turma = 68,50 / 10 = 6,85 | maior = 9,50 | menor = 3,50
-- aprovados: 7 de 10 = 70% | reprovados: 3 de 10 = 30%
SELECT * FROM vw_desempenho_turma WHERE id_turma = 1;

-- Conferência da lotação da turma 4: 5 vagas, 5 matriculados, 0 restantes, 100%
SELECT * FROM vw_turmas_lotacao WHERE id_turma = 4;


-- EXTRAS
-- histórico do aluno 4
CALL sp_historico_aluno(4);

-- CR do aluno 1: (8,50*80 + 9,00*80 + 8,50*80) / 240 = 8,67
SELECT fn_cr_aluno(1);

-- excluir aluno com histórico -> DEVE FALHAR
DELETE FROM aluno WHERE id_aluno = 1;
