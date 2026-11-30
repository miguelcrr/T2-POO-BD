USE sga;

SELECT * FROM vw_turmas_lotacao WHERE id_turma = 4;
CALL sp_matricular_aluno(7, 4);

CALL sp_matricular_aluno(5, 3);

CALL sp_matricular_aluno(19, 6);

CALL sp_matricular_aluno(10, 3);
SELECT * FROM vw_boletim WHERE id_aluno = 10;

UPDATE matricula SET n1 = 11 WHERE id_matricula = 35;

CALL sp_lancar_notas(35, 11, 5, 0);

CALL sp_lancar_notas(33, 6, 5, 2);
SELECT n1, n2, exame, media_final, situacao FROM matricula WHERE id_matricula = 33;

CALL sp_lancar_exame(33, 6);
SELECT n1, n2, exame, media_final, situacao FROM matricula WHERE id_matricula = 33;

CALL sp_lancar_notas(35, 9, 9, 12);
SELECT n1, n2, faltas, fn_frequencia(35) AS frequencia, situacao FROM matricula WHERE id_matricula = 35;

CALL sp_lancar_notas(19, 8, 9, 1);
SELECT * FROM log_nota WHERE id_matricula = 19;

SELECT * FROM vw_boletim;
SELECT * FROM vw_turmas_lotacao;
SELECT * FROM vw_desempenho_turma;

SELECT * FROM vw_desempenho_turma WHERE id_turma = 1;

SELECT * FROM vw_turmas_lotacao WHERE id_turma = 4;

CALL sp_historico_aluno(4);

SELECT fn_cr_aluno(1);

DELETE FROM aluno WHERE id_aluno = 1;
