package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Turma;
import util.ConexaoBD;

public class TurmaDAOImpl implements TurmaDAO {

    // a lotação (matriculados) vem da view vw_turmas_lotacao
    private static final String SELECT =
            "SELECT turma.*, disciplina.nome AS nome_disciplina, professor.nome AS nome_professor, "
          + "vw_turmas_lotacao.matriculados "
          + "FROM turma "
          + "INNER JOIN disciplina ON disciplina.id_disciplina = turma.id_disciplina "
          + "INNER JOIN professor ON professor.id_professor = turma.id_professor "
          + "INNER JOIN vw_turmas_lotacao ON vw_turmas_lotacao.id_turma = turma.id_turma ";

    @Override
    public void inserir(Turma t) throws SQLException {
        String sql = "INSERT INTO turma (id_disciplina, id_professor, semestre, vagas, total_aulas) "
                   + "VALUES (?, ?, ?, ?, ?)";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, t.getIdDisciplina());
        ps.setInt(2, t.getIdProfessor());
        ps.setString(3, t.getSemestre());
        ps.setInt(4, t.getVagas());
        ps.setInt(5, t.getTotalAulas());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void atualizar(Turma t) throws SQLException {
        String sql = "UPDATE turma SET id_disciplina = ?, id_professor = ?, semestre = ?, vagas = ?, "
                   + "total_aulas = ? WHERE id_turma = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, t.getIdDisciplina());
        ps.setInt(2, t.getIdProfessor());
        ps.setString(3, t.getSemestre());
        ps.setInt(4, t.getVagas());
        ps.setInt(5, t.getTotalAulas());
        ps.setInt(6, t.getIdTurma());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void excluir(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("DELETE FROM turma WHERE id_turma = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    @Override
    public Turma buscarPorId(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(SELECT + "WHERE turma.id_turma = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Turma t = null;
        if (rs.next()) {
            t = montar(rs);
        }
        con.close();
        return t;
    }

    @Override
    public List<Turma> listarTodos() throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(SELECT + "ORDER BY turma.semestre DESC, disciplina.nome");
        ResultSet rs = ps.executeQuery();
        List<Turma> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    private Turma montar(ResultSet rs) throws SQLException {
        Turma t = new Turma();
        t.setIdTurma(rs.getInt("id_turma"));
        t.setIdDisciplina(rs.getInt("id_disciplina"));
        t.setNomeDisciplina(rs.getString("nome_disciplina"));
        t.setIdProfessor(rs.getInt("id_professor"));
        t.setNomeProfessor(rs.getString("nome_professor"));
        t.setSemestre(rs.getString("semestre"));
        t.setVagas(rs.getInt("vagas"));
        t.setTotalAulas(rs.getInt("total_aulas"));
        t.setMatriculados(rs.getInt("matriculados"));
        return t;
    }
}
