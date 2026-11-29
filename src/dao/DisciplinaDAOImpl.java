package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Disciplina;
import util.ConexaoBD;

public class DisciplinaDAOImpl implements DisciplinaDAO {

    @Override
    public void inserir(Disciplina d) throws SQLException {
        String sql = "INSERT INTO disciplina (id_curso, nome, carga_horaria, periodo) VALUES (?, ?, ?, ?)";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, d.getIdCurso());
        ps.setString(2, d.getNome());
        ps.setInt(3, d.getCargaHoraria());
        ps.setInt(4, d.getPeriodo());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void atualizar(Disciplina d) throws SQLException {
        String sql = "UPDATE disciplina SET id_curso = ?, nome = ?, carga_horaria = ?, periodo = ? WHERE id_disciplina = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, d.getIdCurso());
        ps.setString(2, d.getNome());
        ps.setInt(3, d.getCargaHoraria());
        ps.setInt(4, d.getPeriodo());
        ps.setInt(5, d.getIdDisciplina());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void excluir(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("DELETE FROM disciplina WHERE id_disciplina = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    @Override
    public Disciplina buscarPorId(int id) throws SQLException {
        String sql = "SELECT disciplina.*, curso.nome AS nome_curso FROM disciplina "
                   + "INNER JOIN curso ON curso.id_curso = disciplina.id_curso "
                   + "WHERE disciplina.id_disciplina = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Disciplina d = null;
        if (rs.next()) {
            d = montar(rs);
        }
        con.close();
        return d;
    }

    @Override
    public List<Disciplina> listarTodos() throws SQLException {
        String sql = "SELECT disciplina.*, curso.nome AS nome_curso FROM disciplina "
                   + "INNER JOIN curso ON curso.id_curso = disciplina.id_curso "
                   + "ORDER BY disciplina.nome";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        List<Disciplina> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    private Disciplina montar(ResultSet rs) throws SQLException {
        Disciplina d = new Disciplina();
        d.setIdDisciplina(rs.getInt("id_disciplina"));
        d.setIdCurso(rs.getInt("id_curso"));
        d.setNomeCurso(rs.getString("nome_curso"));
        d.setNome(rs.getString("nome"));
        d.setCargaHoraria(rs.getInt("carga_horaria"));
        d.setPeriodo(rs.getInt("periodo"));
        return d;
    }
}
