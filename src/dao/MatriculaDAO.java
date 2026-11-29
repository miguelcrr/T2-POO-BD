package dao;

import java.sql.SQLException;
import java.util.List;

import model.Matricula;

public interface MatriculaDAO extends GenericDAO<Matricula> {

    void lancarNotas(int idMatricula, double n1, double n2, int faltas) throws SQLException;

    void lancarExame(int idMatricula, double exame) throws SQLException;

    List<Matricula> listarPorTurma(int idTurma) throws SQLException;

    List<Matricula> historicoAluno(int idAluno) throws SQLException;
}
