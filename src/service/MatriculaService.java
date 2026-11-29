package service;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import dao.MatriculaDAO;
import dao.MatriculaDAOImpl;
import model.Matricula;

public class MatriculaService {

    private MatriculaDAO dao = new MatriculaDAOImpl();

    public void matricular(int idAluno, int idTurma) throws NegocioException {
        Matricula m = new Matricula();
        m.setIdAluno(idAluno);
        m.setIdTurma(idTurma);
        try {
            dao.inserir(m);
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }

    public void lancarNotas(int idMatricula, double n1, double n2, int faltas) throws NegocioException {
        try {
            dao.lancarNotas(idMatricula, n1, n2, faltas);
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }

    public void lancarExame(int idMatricula, double exame) throws NegocioException {
        try {
            dao.lancarExame(idMatricula, exame);
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }

    public List<Matricula> listarPorTurma(int idTurma) throws NegocioException {
        try {
            return dao.listarPorTurma(idTurma);
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }

    // Histórico do aluno. Ordenamos a lista por semestre usando um Comparator.
    public List<Matricula> historico(int idAluno) throws NegocioException {
        try {
            List<Matricula> lista = dao.historicoAluno(idAluno);

            Collections.sort(lista, new Comparator<Matricula>() {
                @Override
                public int compare(Matricula m1, Matricula m2) {
                    return m1.getSemestre().compareTo(m2.getSemestre());
                }
            });

            return lista;
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }
}
