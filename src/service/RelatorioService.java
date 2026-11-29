package service;

import java.sql.SQLException;
import java.util.List;

import dao.RelatorioDAO;
import model.DesempenhoTurma;
import model.LotacaoTurma;

public class RelatorioService {

    private RelatorioDAO dao = new RelatorioDAO();

    public List<LotacaoTurma> lotacao() throws NegocioException {
        try {
            return dao.lotacao();
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }

    public List<DesempenhoTurma> desempenho() throws NegocioException {
        try {
            return dao.desempenho();
        } catch (SQLException e) {
            throw CadastroService.erro(e);
        }
    }
}
