-- ============================================
-- SGA - 02 - Functions, Views, Procedures e Triggers
-- Rodar depois do 01 e antes do 03
-- ============================================
USE sga;

-- ============================================
-- FUNCTIONS
-- ============================================

-- RN01 e RN03: calcula a média final
DELIMITER //

CREATE FUNCTION fn_calcular_media(p_n1 DECIMAL(4,2), p_n2 DECIMAL(4,2), p_exame DECIMAL(4,2))
RETURNS DECIMAL(4,2)
DETERMINISTIC
BEGIN
    DECLARE v_media DECIMAL(4,2);

    IF p_n1 IS NULL OR p_n2 IS NULL THEN
        RETURN NULL;
    END IF;

    SET v_media = (p_n1 + p_n2) / 2;

    -- se ficou de exame e já fez o exame
    IF p_exame IS NOT NULL AND v_media >= 4 AND v_media < 7 THEN
        SET v_media = (v_media + p_exame) / 2;
    END IF;

    RETURN v_media;
END //

DELIMITER ;


-- Frequência em % = (total de aulas - faltas) / total de aulas * 100
DELIMITER //

CREATE FUNCTION fn_frequencia(p_id_matricula INT)
RETURNS DECIMAL(5,2)
READS SQL DATA
BEGIN
    DECLARE v_total_aulas INT;
    DECLARE v_faltas INT;

    SELECT turma.total_aulas, matricula.faltas
    INTO v_total_aulas, v_faltas
    FROM matricula
    INNER JOIN turma ON turma.id_turma = matricula.id_turma
    WHERE matricula.id_matricula = p_id_matricula;

    RETURN (v_total_aulas - v_faltas) * 100 / v_total_aulas;
END //

DELIMITER ;


-- RN02, RN03 e RN04: devolve a situação do aluno na turma
DELIMITER //

CREATE FUNCTION fn_situacao(p_id_matricula INT)
RETURNS VARCHAR(25)
READS SQL DATA
BEGIN
    DECLARE v_n1 DECIMAL(4,2);
    DECLARE v_n2 DECIMAL(4,2);
    DECLARE v_exame DECIMAL(4,2);
    DECLARE v_media DECIMAL(4,2);

    SELECT n1, n2, exame
    INTO v_n1, v_n2, v_exame
    FROM matricula
    WHERE id_matricula = p_id_matricula;

    -- ainda não tem as duas notas
    IF v_n1 IS NULL OR v_n2 IS NULL THEN
        RETURN 'Cursando';
    END IF;

    -- RN04: frequência mínima de 75%
    IF fn_frequencia(p_id_matricula) < 75 THEN
        RETURN 'Reprovado por falta';
    END IF;

    SET v_media = (v_n1 + v_n2) / 2;

    IF v_media >= 7 THEN
        RETURN 'Aprovado';
    END IF;

    IF v_media < 4 THEN
        RETURN 'Reprovado por nota';
    END IF;

    -- média entre 4 e 6,9
    IF v_exame IS NULL THEN
        RETURN 'Em exame';
    END IF;

    IF fn_calcular_media(v_n1, v_n2, v_exame) >= 5 THEN
        RETURN 'Aprovado';
    ELSE
        RETURN 'Reprovado por nota';
    END IF;
END //

DELIMITER ;


-- (opcional) Coeficiente de rendimento: média ponderada pela carga horária
DELIMITER //

CREATE FUNCTION fn_cr_aluno(p_id_aluno INT)
RETURNS DECIMAL(4,2)
READS SQL DATA
BEGIN
    DECLARE v_cr DECIMAL(4,2);

    SELECT SUM(matricula.media_final * disciplina.carga_horaria) / SUM(disciplina.carga_horaria)
    INTO v_cr
    FROM matricula
    INNER JOIN turma ON turma.id_turma = matricula.id_turma
    INNER JOIN disciplina ON disciplina.id_disciplina = turma.id_disciplina
    WHERE matricula.id_aluno = p_id_aluno
      AND matricula.media_final IS NOT NULL
      AND matricula.situacao <> 'Em exame';

    RETURN v_cr;
END //

DELIMITER ;


-- ============================================
-- VIEWS
-- ============================================

CREATE VIEW vw_boletim AS
SELECT
    matricula.id_matricula,
    aluno.id_aluno,
    aluno.nome AS aluno,
    aluno.ra,
    turma.id_turma,
    disciplina.nome AS disciplina,
    turma.semestre,
    matricula.n1,
    matricula.n2,
    matricula.exame,
    matricula.media_final,
    matricula.faltas,
    fn_frequencia(matricula.id_matricula) AS frequencia,
    matricula.situacao
FROM matricula
INNER JOIN aluno ON aluno.id_aluno = matricula.id_aluno
INNER JOIN turma ON turma.id_turma = matricula.id_turma
INNER JOIN disciplina ON disciplina.id_disciplina = turma.id_disciplina;


-- LEFT JOIN para aparecer também turma sem nenhum aluno
CREATE VIEW vw_turmas_lotacao AS
SELECT
    turma.id_turma,
    turma.semestre,
    disciplina.nome AS disciplina,
    professor.nome AS professor,
    turma.vagas,
    COUNT(matricula.id_matricula) AS matriculados,
    turma.vagas - COUNT(matricula.id_matricula) AS vagas_restantes,
    ROUND(COUNT(matricula.id_matricula) * 100 / turma.vagas, 2) AS percentual_ocupacao
FROM turma
INNER JOIN disciplina ON disciplina.id_disciplina = turma.id_disciplina
INNER JOIN professor ON professor.id_professor = turma.id_professor
LEFT JOIN matricula ON matricula.id_turma = turma.id_turma
GROUP BY turma.id_turma, turma.semestre, disciplina.nome, professor.nome, turma.vagas;


CREATE VIEW vw_desempenho_turma AS
SELECT
    turma.id_turma,
    turma.semestre,
    disciplina.nome AS disciplina,
    COUNT(matricula.id_matricula) AS matriculados,
    ROUND(AVG(matricula.media_final), 2) AS media_turma,
    MAX(matricula.media_final) AS maior_nota,
    MIN(matricula.media_final) AS menor_nota,
    ROUND(SUM(CASE WHEN matricula.situacao = 'Aprovado' THEN 1 ELSE 0 END) * 100
          / COUNT(matricula.id_matricula), 2) AS percentual_aprovados,
    ROUND(SUM(CASE WHEN matricula.situacao LIKE 'Reprovado%' THEN 1 ELSE 0 END) * 100
          / COUNT(matricula.id_matricula), 2) AS percentual_reprovados
FROM turma
INNER JOIN disciplina ON disciplina.id_disciplina = turma.id_disciplina
INNER JOIN matricula ON matricula.id_turma = turma.id_turma
GROUP BY turma.id_turma, turma.semestre, disciplina.nome;


-- ============================================
-- STORED PROCEDURES
-- ============================================

-- Matricula o aluno conferindo RN09 (status), RN05 (vagas) e RN06 (pré-requisitos)
DELIMITER //

CREATE PROCEDURE sp_matricular_aluno(
    IN p_id_aluno INT,
    IN p_id_turma INT
)
BEGIN
    DECLARE v_status VARCHAR(10);
    DECLARE v_vagas INT;
    DECLARE v_matriculados INT;
    DECLARE v_id_disciplina INT;
    DECLARE v_qtd_requisitos INT;
    DECLARE v_qtd_aprovados INT;

    -- RN09: só aluno Ativo pode se matricular
    SELECT status INTO v_status
    FROM aluno
    WHERE id_aluno = p_id_aluno;

    IF v_status <> 'Ativo' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Aluno trancado ou formado não pode se matricular.';
    END IF;

    -- RN05: a turma precisa ter vaga
    SELECT vagas, id_disciplina INTO v_vagas, v_id_disciplina
    FROM turma
    WHERE id_turma = p_id_turma;

    SELECT COUNT(*) INTO v_matriculados
    FROM matricula
    WHERE id_turma = p_id_turma;

    IF v_matriculados >= v_vagas THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Turma sem vagas disponíveis.';
    END IF;

    -- RN06: quantos pré-requisitos a disciplina tem
    SELECT COUNT(*) INTO v_qtd_requisitos
    FROM pre_requisito
    WHERE id_disciplina = v_id_disciplina;

    -- e em quantos deles o aluno já foi aprovado
    SELECT COUNT(DISTINCT pre_requisito.id_disciplina_requisito) INTO v_qtd_aprovados
    FROM pre_requisito
    INNER JOIN turma ON turma.id_disciplina = pre_requisito.id_disciplina_requisito
    INNER JOIN matricula ON matricula.id_turma = turma.id_turma
    WHERE pre_requisito.id_disciplina = v_id_disciplina
      AND matricula.id_aluno = p_id_aluno
      AND matricula.situacao = 'Aprovado';

    IF v_qtd_aprovados < v_qtd_requisitos THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Aluno não foi aprovado nos pré-requisitos da disciplina.';
    END IF;

    INSERT INTO matricula (id_aluno, id_turma)
    VALUES (p_id_aluno, p_id_turma);
END //

DELIMITER ;


-- Lança N1, N2 e faltas e recalcula a média e a situação
DELIMITER //

CREATE PROCEDURE sp_lancar_notas(
    IN p_id_matricula INT,
    IN p_n1 DECIMAL(4,2),
    IN p_n2 DECIMAL(4,2),
    IN p_faltas INT
)
BEGIN
    DECLARE v_situacao VARCHAR(25);

    -- RN07
    IF p_n1 < 0 OR p_n1 > 10 OR p_n2 < 0 OR p_n2 > 10 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'As notas devem estar entre 0 e 10.';
    END IF;

    UPDATE matricula
    SET n1 = p_n1, n2 = p_n2, faltas = p_faltas
    WHERE id_matricula = p_id_matricula;

    SET v_situacao = fn_situacao(p_id_matricula);

    UPDATE matricula
    SET media_final = fn_calcular_media(n1, n2, exame),
        situacao = v_situacao
    WHERE id_matricula = p_id_matricula;
END //

DELIMITER ;


-- Lança a nota do exame (só para quem está "Em exame")
DELIMITER //

CREATE PROCEDURE sp_lancar_exame(
    IN p_id_matricula INT,
    IN p_exame DECIMAL(4,2)
)
BEGIN
    DECLARE v_situacao VARCHAR(25);

    SELECT situacao INTO v_situacao
    FROM matricula
    WHERE id_matricula = p_id_matricula;

    IF v_situacao <> 'Em exame' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'O exame só pode ser lançado para aluno em exame.';
    END IF;

    IF p_exame < 0 OR p_exame > 10 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'A nota do exame deve estar entre 0 e 10.';
    END IF;

    UPDATE matricula
    SET exame = p_exame
    WHERE id_matricula = p_id_matricula;

    SET v_situacao = fn_situacao(p_id_matricula);

    UPDATE matricula
    SET media_final = fn_calcular_media(n1, n2, exame),
        situacao = v_situacao
    WHERE id_matricula = p_id_matricula;
END //

DELIMITER ;


-- Histórico do aluno ordenado por semestre
DELIMITER //

CREATE PROCEDURE sp_historico_aluno(
    IN p_id_aluno INT
)
BEGIN
    SELECT *
    FROM vw_boletim
    WHERE id_aluno = p_id_aluno
    ORDER BY semestre, disciplina;
END //

DELIMITER ;


-- ============================================
-- TRIGGERS
-- ============================================

-- Não deixa matricular se a turma estiver cheia
DELIMITER //

CREATE TRIGGER trg_valida_vagas
BEFORE INSERT ON matricula
FOR EACH ROW
BEGIN
    DECLARE v_vagas INT;
    DECLARE v_matriculados INT;

    SELECT vagas INTO v_vagas
    FROM turma
    WHERE id_turma = NEW.id_turma;

    SELECT COUNT(*) INTO v_matriculados
    FROM matricula
    WHERE id_turma = NEW.id_turma;

    IF v_matriculados >= v_vagas THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Turma sem vagas disponíveis.';
    END IF;
END //

DELIMITER ;


-- Recalcula a média e a situação sempre que a matrícula é alterada.
-- Aqui usamos os valores NEW (os que estão sendo gravados agora).
DELIMITER //

CREATE TRIGGER trg_atualiza_situacao
BEFORE UPDATE ON matricula
FOR EACH ROW
BEGIN
    DECLARE v_total_aulas INT;
    DECLARE v_frequencia DECIMAL(5,2);
    DECLARE v_media DECIMAL(4,2);

    SELECT total_aulas INTO v_total_aulas
    FROM turma
    WHERE id_turma = NEW.id_turma;

    SET v_frequencia = (v_total_aulas - NEW.faltas) * 100 / v_total_aulas;
    SET v_media = (NEW.n1 + NEW.n2) / 2;
    SET NEW.media_final = fn_calcular_media(NEW.n1, NEW.n2, NEW.exame);

    IF NEW.n1 IS NULL OR NEW.n2 IS NULL THEN
        SET NEW.situacao = 'Cursando';
    ELSEIF v_frequencia < 75 THEN
        SET NEW.situacao = 'Reprovado por falta';
    ELSEIF v_media >= 7 THEN
        SET NEW.situacao = 'Aprovado';
    ELSEIF v_media < 4 THEN
        SET NEW.situacao = 'Reprovado por nota';
    ELSEIF NEW.exame IS NULL THEN
        SET NEW.situacao = 'Em exame';
    ELSEIF NEW.media_final >= 5 THEN
        SET NEW.situacao = 'Aprovado';
    ELSE
        SET NEW.situacao = 'Reprovado por nota';
    END IF;
END //

DELIMITER ;


-- RN08: grava no log_nota cada nota alterada
-- (IFNULL troca o NULL por -1 para conseguir comparar quando a nota ainda não existia)
DELIMITER //

CREATE TRIGGER trg_auditoria_nota
AFTER UPDATE ON matricula
FOR EACH ROW
BEGIN
    IF IFNULL(NEW.n1, -1) <> IFNULL(OLD.n1, -1) THEN
        INSERT INTO log_nota (id_matricula, campo, valor_anterior, valor_novo)
        VALUES (NEW.id_matricula, 'n1', OLD.n1, NEW.n1);
    END IF;

    IF IFNULL(NEW.n2, -1) <> IFNULL(OLD.n2, -1) THEN
        INSERT INTO log_nota (id_matricula, campo, valor_anterior, valor_novo)
        VALUES (NEW.id_matricula, 'n2', OLD.n2, NEW.n2);
    END IF;

    IF IFNULL(NEW.exame, -1) <> IFNULL(OLD.exame, -1) THEN
        INSERT INTO log_nota (id_matricula, campo, valor_anterior, valor_novo)
        VALUES (NEW.id_matricula, 'exame', OLD.exame, NEW.exame);
    END IF;
END //

DELIMITER ;


-- (opcional) Não deixa excluir aluno que já tem matrícula
DELIMITER //

CREATE TRIGGER trg_bloqueia_exclusao_aluno
BEFORE DELETE ON aluno
FOR EACH ROW
BEGIN
    DECLARE v_qtd INT;

    SELECT COUNT(*) INTO v_qtd
    FROM matricula
    WHERE id_aluno = OLD.id_aluno;

    IF v_qtd > 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Aluno possui histórico e não pode ser excluído. Mude o status para Trancado ou Formado.';
    END IF;
END //

DELIMITER ;
