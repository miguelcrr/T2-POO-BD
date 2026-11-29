package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Matricula;
import util.ConexaoBD;

// As regras de matrícula e de notas estão no banco (procedures e triggers).
// Aqui o Java só chama as procedures com CALL e lê a view vw_boletim.
public class MatriculaDAOImpl implements MatriculaDAO {

    // matricular = CALL sp_matricular_aluno (confere status, vagas e pré-requisito)
    @Override
    public void inserir(Matricula m) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        CallableStatement cs = con.prepareCall("CALL sp_matricular_aluno(?, ?)");
        cs.setInt(1, m.getIdAluno());
        cs.setInt(2, m.getIdTurma());
        cs.execute();
        con.close();
    }

    // atualizar = lançar as notas
    @Override
    public void atualizar(Matricula m) throws SQLException {
        lancarNotas(m.getIdMatricula(), m.getN1(), m.getN2(), m.getFaltas());
    }

    @Override
    public void excluir(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("DELETE FROM matricula WHERE id_matricula = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    @Override
    public Matricula buscarPorId(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM vw_boletim WHERE id_matricula = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Matricula m = null;
        if (rs.next()) {
            m = montar(rs);
        }
        con.close();
        return m;
    }

    @Override
    public List<Matricula> listarTodos() throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM vw_boletim");
        ResultSet rs = ps.executeQuery();
        List<Matricula> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    @Override
    public void lancarNotas(int idMatricula, double n1, double n2, int faltas) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        CallableStatement cs = con.prepareCall("CALL sp_lancar_notas(?, ?, ?, ?)");
        cs.setInt(1, idMatricula);
        cs.setDouble(2, n1);
        cs.setDouble(3, n2);
        cs.setInt(4, faltas);
        cs.execute();
        con.close();
    }

    @Override
    public void lancarExame(int idMatricula, double exame) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        CallableStatement cs = con.prepareCall("CALL sp_lancar_exame(?, ?)");
        cs.setInt(1, idMatricula);
        cs.setDouble(2, exame);
        cs.execute();
        con.close();
    }

    @Override
    public List<Matricula> listarPorTurma(int idTurma) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM vw_boletim WHERE id_turma = ? ORDER BY aluno");
        ps.setInt(1, idTurma);
        ResultSet rs = ps.executeQuery();
        List<Matricula> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    @Override
    public List<Matricula> historicoAluno(int idAluno) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        CallableStatement cs = con.prepareCall("CALL sp_historico_aluno(?)");
        cs.setInt(1, idAluno);
        ResultSet rs = cs.executeQuery();
        List<Matricula> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    private Matricula montar(ResultSet rs) throws SQLException {
        Matricula m = new Matricula();
        m.setIdMatricula(rs.getInt("id_matricula"));
        m.setIdAluno(rs.getInt("id_aluno"));
        m.setNomeAluno(rs.getString("aluno"));
        m.setRa(rs.getString("ra"));
        m.setIdTurma(rs.getInt("id_turma"));
        m.setDisciplina(rs.getString("disciplina"));
        m.setSemestre(rs.getString("semestre"));
        // as notas podem estar vazias (NULL) no banco, por isso getObject
        m.setN1(rs.getObject("n1", Double.class));
        m.setN2(rs.getObject("n2", Double.class));
        m.setExame(rs.getObject("exame", Double.class));
        m.setMediaFinal(rs.getObject("media_final", Double.class));
        m.setFrequencia(rs.getObject("frequencia", Double.class));
        m.setFaltas(rs.getInt("faltas"));
        m.setSituacao(rs.getString("situacao"));
        return m;
    }
}
