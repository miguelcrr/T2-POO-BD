package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import model.DesempenhoTurma;
import model.LotacaoTurma;
import service.NegocioException;
import service.RelatorioService;

// Mostra as views vw_turmas_lotacao e vw_desempenho_turma
public class TelaRelatorios extends VBox {

    private RelatorioService service = new RelatorioService();
    private TableView<LotacaoTurma> tabelaLotacao = new TableView<>();
    private TableView<DesempenhoTurma> tabelaDesempenho = new TableView<>();

    public TelaRelatorios() {
        setPadding(new Insets(10));
        setSpacing(10);

        colunaLotacao("Turma", "idTurma");
        colunaLotacao("Semestre", "semestre");
        colunaLotacao("Disciplina", "disciplina");
        colunaLotacao("Professor", "professor");
        colunaLotacao("Vagas", "vagas");
        colunaLotacao("Matriculados", "matriculados");
        colunaLotacao("Vagas restantes", "vagasRestantes");
        colunaLotacao("Ocupação %", "percentualOcupacao");

        colunaDesempenho("Turma", "idTurma");
        colunaDesempenho("Semestre", "semestre");
        colunaDesempenho("Disciplina", "disciplina");
        colunaDesempenho("Alunos", "matriculados");
        colunaDesempenho("Média da turma", "mediaTurma");
        colunaDesempenho("Maior nota", "maiorNota");
        colunaDesempenho("Menor nota", "menorNota");
        colunaDesempenho("% Aprovados", "percentualAprovados");
        colunaDesempenho("% Reprovados", "percentualReprovados");

        getChildren().addAll(
                new Label("Lotação das turmas"), tabelaLotacao,
                new Label("Desempenho das turmas"), tabelaDesempenho);

        try {
            tabelaLotacao.setItems(FXCollections.observableArrayList(service.lotacao()));
            tabelaDesempenho.setItems(FXCollections.observableArrayList(service.desempenho()));
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void colunaLotacao(String titulo, String atributo) {
        TableColumn<LotacaoTurma, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabelaLotacao.getColumns().add(col);
    }

    private void colunaDesempenho(String titulo, String atributo) {
        TableColumn<DesempenhoTurma, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabelaDesempenho.getColumns().add(col);
    }
}
