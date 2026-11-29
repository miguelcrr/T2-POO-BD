package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.DesempenhoTurma;
import model.LotacaoTurma;
import util.ConexaoBD;

// Lê as views de relatório (não é entidade, então não usa o GenericDAO)
public class RelatorioDAO {

    public List<LotacaoTurma> lotacao() throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM vw_turmas_lotacao ORDER BY semestre, id_turma");
        ResultSet rs = ps.executeQuery();
        List<LotacaoTurma> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(new LotacaoTurma(
                    rs.getInt("id_turma"),
                    rs.getString("semestre"),
                    rs.getString("disciplina"),
                    rs.getString("professor"),
                    rs.getInt("vagas"),
                    rs.getInt("matriculados"),
                    rs.getInt("vagas_restantes"),
                    rs.getDouble("percentual_ocupacao")));
        }
        con.close();
        return lista;
    }

    public List<DesempenhoTurma> desempenho() throws SQLException {
        Connection con = ConexaoBD.getConexao();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM vw_desempenho_turma ORDER BY semestre, id_turma");
        ResultSet rs = ps.executeQuery();
        List<DesempenhoTurma> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(new DesempenhoTurma(
                    rs.getInt("id_turma"),
                    rs.getString("semestre"),
                    rs.getString("disciplina"),
                    rs.getInt("matriculados"),
                    rs.getObject("media_turma", Double.class),
                    rs.getObject("maior_nota", Double.class),
                    rs.getObject("menor_nota", Double.class),
                    rs.getObject("percentual_aprovados", Double.class),
                    rs.getObject("percentual_reprovados", Double.class)));
        }
        con.close();
        return lista;
    }
}
