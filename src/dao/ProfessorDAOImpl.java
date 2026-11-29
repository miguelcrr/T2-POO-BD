package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Professor;
import util.ConexaoBD;

public class ProfessorDAOImpl implements ProfessorDAO {

    @Override
    public void inserir(Professor p) throws SQLException {
        String sql = "INSERT INTO professor (nome, cpf, email, titulacao, data_admissao) VALUES (?, ?, ?, ?, ?)";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getNome());
        ps.setString(2, p.getCpf());
        ps.setString(3, p.getEmail());
        ps.setString(4, p.getTitulacao());
        ps.setDate(5, Date.valueOf(p.getDataAdmissao()));
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void atualizar(Professor p) throws SQLException {
        String sql = "UPDATE professor SET nome = ?, cpf = ?, email = ?, titulacao = ?, data_admissao = ? "
                   + "WHERE id_professor = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getNome());
        ps.setString(2, p.getCpf());
        ps.setString(3, p.getEmail());
        ps.setString(4, p.getTitulacao());
        ps.setDate(5, Date.valueOf(p.getDataAdmissao()));
        ps.setInt(6, p.getIdProfessor());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void excluir(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("DELETE FROM professor WHERE id_professor = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    @Override
    public Professor buscarPorId(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM professor WHERE id_professor = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Professor p = null;
        if (rs.next()) {
            p = montar(rs);
        }
        con.close();
        return p;
    }

    @Override
    public List<Professor> listarTodos() throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM professor ORDER BY nome");
        ResultSet rs = ps.executeQuery();
        List<Professor> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    private Professor montar(ResultSet rs) throws SQLException {
        Professor p = new Professor();
        p.setIdProfessor(rs.getInt("id_professor"));
        p.setNome(rs.getString("nome"));
        p.setCpf(rs.getString("cpf"));
        p.setEmail(rs.getString("email"));
        p.setTitulacao(rs.getString("titulacao"));
        p.setDataAdmissao(rs.getDate("data_admissao").toLocalDate());
        return p;
    }
}
