package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Curso;
import util.ConexaoBD;

public class CursoDAOImpl implements CursoDAO {

    @Override
    public void inserir(Curso c) throws SQLException {
        String sql = "INSERT INTO curso (nome, carga_horaria_total, turno) VALUES (?, ?, ?)";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, c.getNome());
        ps.setInt(2, c.getCargaHorariaTotal());
        ps.setString(3, c.getTurno());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void atualizar(Curso c) throws SQLException {
        String sql = "UPDATE curso SET nome = ?, carga_horaria_total = ?, turno = ? WHERE id_curso = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, c.getNome());
        ps.setInt(2, c.getCargaHorariaTotal());
        ps.setString(3, c.getTurno());
        ps.setInt(4, c.getIdCurso());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void excluir(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("DELETE FROM curso WHERE id_curso = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    @Override
    public Curso buscarPorId(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM curso WHERE id_curso = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Curso c = null;
        if (rs.next()) {
            c = montar(rs);
        }
        con.close();
        return c;
    }

    @Override
    public List<Curso> listarTodos() throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM curso ORDER BY nome");
        ResultSet rs = ps.executeQuery();
        List<Curso> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    // transforma a linha do banco em um objeto Curso
    private Curso montar(ResultSet rs) throws SQLException {
        Curso c = new Curso();
        c.setIdCurso(rs.getInt("id_curso"));
        c.setNome(rs.getString("nome"));
        c.setCargaHorariaTotal(rs.getInt("carga_horaria_total"));
        c.setTurno(rs.getString("turno"));
        return c;
    }
}
