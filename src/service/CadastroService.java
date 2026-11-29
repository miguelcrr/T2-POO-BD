package service;

import java.sql.SQLException;
import java.util.List;

import dao.AlunoDAO;
import dao.AlunoDAOImpl;
import dao.CursoDAO;
import dao.CursoDAOImpl;
import dao.DisciplinaDAO;
import dao.DisciplinaDAOImpl;
import dao.ProfessorDAO;
import dao.ProfessorDAOImpl;
import dao.TurmaDAO;
import dao.TurmaDAOImpl;
import model.Aluno;
import model.Curso;
import model.Disciplina;
import model.Professor;
import model.Turma;

// Serviço dos cadastros. Chama o DAO e, se der erro no banco,
// transforma a SQLException em NegocioException para a tela mostrar.
// Regra usada no salvar: id 0 = registro novo (insere), senão atualiza.
public class CadastroService {

    private CursoDAO cursoDAO = new CursoDAOImpl();
    private DisciplinaDAO disciplinaDAO = new DisciplinaDAOImpl();
    private ProfessorDAO professorDAO = new ProfessorDAOImpl();
    private AlunoDAO alunoDAO = new AlunoDAOImpl();
    private TurmaDAO turmaDAO = new TurmaDAOImpl();

    // monta a mensagem de erro a partir do erro do banco
    public static NegocioException erro(SQLException e) {
        // 45000 = erro lançado pelas nossas procedures/triggers (SIGNAL)
        if ("45000".equals(e.getSQLState())) {
            return new NegocioException(e.getMessage());
        }
        // 1062 = valor repetido em campo UNIQUE
        if (e.getErrorCode() == 1062) {
            return new NegocioException("Já existe um cadastro com esse CPF, e-mail, RA ou nome.");
        }
        // 1451 = registro usado em outra tabela (chave estrangeira)
        if (e.getErrorCode() == 1451) {
            return new NegocioException("Não é possível excluir: o registro está sendo usado em outro cadastro.");
        }
        return new NegocioException("Erro no banco de dados: " + e.getMessage());
    }

    // ---------- CURSO ----------
    public List<Curso> listarCursos() throws NegocioException {
        try {
            return cursoDAO.listarTodos();
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void salvarCurso(Curso c) throws NegocioException {
        try {
            if (c.getIdCurso() == 0) {
                cursoDAO.inserir(c);
            } else {
                cursoDAO.atualizar(c);
            }
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void excluirCurso(int id) throws NegocioException {
        try {
            cursoDAO.excluir(id);
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    // ---------- DISCIPLINA ----------
    public List<Disciplina> listarDisciplinas() throws NegocioException {
        try {
            return disciplinaDAO.listarTodos();
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void salvarDisciplina(Disciplina d) throws NegocioException {
        try {
            if (d.getIdDisciplina() == 0) {
                disciplinaDAO.inserir(d);
            } else {
                disciplinaDAO.atualizar(d);
            }
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void excluirDisciplina(int id) throws NegocioException {
        try {
            disciplinaDAO.excluir(id);
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    // ---------- PROFESSOR ----------
    public List<Professor> listarProfessores() throws NegocioException {
        try {
            return professorDAO.listarTodos();
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void salvarProfessor(Professor p) throws NegocioException {
        try {
            if (p.getIdProfessor() == 0) {
                professorDAO.inserir(p);
            } else {
                professorDAO.atualizar(p);
            }
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void excluirProfessor(int id) throws NegocioException {
        try {
            professorDAO.excluir(id);
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    // ---------- ALUNO ----------
    public List<Aluno> listarAlunos() throws NegocioException {
        try {
            return alunoDAO.listarTodos();
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void salvarAluno(Aluno a) throws NegocioException {
        try {
            if (a.getIdAluno() == 0) {
                alunoDAO.inserir(a);
            } else {
                alunoDAO.atualizar(a);
            }
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void excluirAluno(int id) throws NegocioException {
        try {
            alunoDAO.excluir(id);
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    // ---------- TURMA ----------
    public List<Turma> listarTurmas() throws NegocioException {
        try {
            return turmaDAO.listarTodos();
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void salvarTurma(Turma t) throws NegocioException {
        try {
            if (t.getIdTurma() == 0) {
                turmaDAO.inserir(t);
            } else {
                turmaDAO.atualizar(t);
            }
        } catch (SQLException e) {
            throw erro(e);
        }
    }

    public void excluirTurma(int id) throws NegocioException {
        try {
            turmaDAO.excluir(id);
        } catch (SQLException e) {
            throw erro(e);
        }
    }
}
