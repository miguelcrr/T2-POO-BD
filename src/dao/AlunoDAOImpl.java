package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Aluno;
import util.ConexaoBD;

public class AlunoDAOImpl implements AlunoDAO {

    @Override
    public void inserir(Aluno a) throws SQLException {
        String sql = "INSERT INTO aluno (ra, nome, cpf, email, data_nascimento, id_curso, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, a.getRa());
        ps.setString(2, a.getNome());
        ps.setString(3, a.getCpf());
        ps.setString(4, a.getEmail());
        ps.setDate(5, Date.valueOf(a.getDataNascimento()));
        ps.setInt(6, a.getIdCurso());
        ps.setString(7, a.getStatus());
        ps.executeUpdate();
        con.close();
    }

    @Override
    public void atualizar(Aluno a) throws SQLException {
        String sql = "UPDATE aluno SET ra = ?, nome = ?, cpf = ?, email = ?, data_nascimento = ?, "
                   + "id_curso = ?, status = ? WHERE id_aluno = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, a.getRa());
        ps.setString(2, a.getNome());
        ps.setString(3, a.getCpf());
        ps.setString(4, a.getEmail());
        ps.setDate(5, Date.valueOf(a.getDataNascimento()));
        ps.setInt(6, a.getIdCurso());
        ps.setString(7, a.getStatus());
        ps.setInt(8, a.getIdAluno());
        ps.executeUpdate();
        con.close();
    }

    // se o aluno tiver matrícula, a trigger trg_bloqueia_exclusao_aluno não deixa excluir
    @Override
    public void excluir(int id) throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("DELETE FROM aluno WHERE id_aluno = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    @Override
    public Aluno buscarPorId(int id) throws SQLException {
        String sql = "SELECT aluno.*, curso.nome AS nome_curso FROM aluno "
                   + "INNER JOIN curso ON curso.id_curso = aluno.id_curso "
                   + "WHERE aluno.id_aluno = ?";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Aluno a = null;
        if (rs.next()) {
            a = montar(rs);
        }
        con.close();
        return a;
    }

    @Override
    public List<Aluno> listarTodos() throws SQLException {
        String sql = "SELECT aluno.*, curso.nome AS nome_curso FROM aluno "
                   + "INNER JOIN curso ON curso.id_curso = aluno.id_curso "
                   + "ORDER BY aluno.nome";
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        List<Aluno> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        con.close();
        return lista;
    }

    private Aluno montar(ResultSet rs) throws SQLException {
        Aluno a = new Aluno();
        a.setIdAluno(rs.getInt("id_aluno"));
        a.setRa(rs.getString("ra"));
        a.setNome(rs.getString("nome"));
        a.setCpf(rs.getString("cpf"));
        a.setEmail(rs.getString("email"));
        a.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
        a.setIdCurso(rs.getInt("id_curso"));
        a.setNomeCurso(rs.getString("nome_curso"));
        a.setStatus(rs.getString("status"));
        return a;
    }
}
