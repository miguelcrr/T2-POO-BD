package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import model.Matricula;
import model.Turma;
import service.CadastroService;
import service.MatriculaService;
import service.NegocioException;

// Tela para lançar N1, N2, faltas e exame.
// Quem calcula a média e a situação é o banco (procedures + trigger).
public class TelaNotas extends BorderPane {

    private CadastroService cadastroService = new CadastroService();
    private MatriculaService matriculaService = new MatriculaService();

    private ComboBox<Turma> cbTurma = new ComboBox<>();
    private TableView<Matricula> tabela = new TableView<>();
    private Label lblAluno = new Label("Clique em um aluno na tabela");
    private TextField txtN1 = new TextField();
    private TextField txtN2 = new TextField();
    private TextField txtFaltas = new TextField();
    private TextField txtExame = new TextField();
    private Matricula selecionada = null;

    public TelaNotas() {
        setPadding(new Insets(10));

        cbTurma.setPrefWidth(350);
        cbTurma.setOnAction(e -> carregarMatriculas());
        HBox topo = new HBox(8, new Label("Turma:"), cbTurma);
        topo.setPadding(new Insets(0, 0, 10, 0));

        addColuna("RA", "ra");
        addColuna("Aluno", "nomeAluno");
        addColuna("N1", "n1");
        addColuna("N2", "n2");
        addColuna("Exame", "exame");
        addColuna("Faltas", "faltas");
        addColuna("Frequência %", "frequencia");
        addColuna("Média final", "mediaFinal");
        addColuna("Situação", "situacao");
        tabela.setOnMouseClicked(e -> {
            if (tabela.getSelectionModel().getSelectedItem() != null) {
                preencher(tabela.getSelectionModel().getSelectedItem());
            }
        });

        Button btnNotas = new Button("Lançar notas");
        Button btnExame = new Button("Lançar exame");
        btnNotas.setOnAction(e -> lancarNotas());
        btnExame.setOnAction(e -> lancarExame());

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(0, 0, 0, 10));
        form.add(lblAluno, 0, 0, 2, 1);
        form.addRow(1, new Label("N1:"), txtN1);
        form.addRow(2, new Label("N2:"), txtN2);
        form.addRow(3, new Label("Faltas:"), txtFaltas);
        form.add(btnNotas, 1, 4);
        form.addRow(5, new Label("Exame:"), txtExame);
        form.add(btnExame, 1, 6);

        setTop(topo);
        setCenter(tabela);
        setRight(form);

        try {
            cbTurma.setItems(FXCollections.observableArrayList(cadastroService.listarTurmas()));
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Matricula, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    private void carregarMatriculas() {
        if (cbTurma.getValue() == null) {
            return;
        }
        try {
            int idTurma = cbTurma.getValue().getIdTurma();
            tabela.setItems(FXCollections.observableArrayList(matriculaService.listarPorTurma(idTurma)));
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void preencher(Matricula m) {
        selecionada = m;
        lblAluno.setText(m.getNomeAluno() + " - " + m.getSituacao());
        txtN1.setText(m.getN1() == null ? "" : String.valueOf(m.getN1()));
        txtN2.setText(m.getN2() == null ? "" : String.valueOf(m.getN2()));
        txtFaltas.setText(String.valueOf(m.getFaltas()));
        txtExame.setText(m.getExame() == null ? "" : String.valueOf(m.getExame()));
    }

    private void lancarNotas() {
        if (selecionada == null) {
            Alerta.erro("Clique em um aluno na tabela.");
            return;
        }
        try {
            // replace para aceitar 7,5 ou 7.5
            double n1 = Double.parseDouble(txtN1.getText().replace(",", "."));
            double n2 = Double.parseDouble(txtN2.getText().replace(",", "."));
            int faltas = Integer.parseInt(txtFaltas.getText());

            matriculaService.lancarNotas(selecionada.getIdMatricula(), n1, n2, faltas);
            Alerta.info("Notas lançadas!");
            carregarMatriculas();
        } catch (NumberFormatException e) {
            Alerta.erro("Digite números válidos nas notas e nas faltas.");
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void lancarExame() {
        if (selecionada == null) {
            Alerta.erro("Clique em um aluno na tabela.");
            return;
        }
        try {
            double exame = Double.parseDouble(txtExame.getText().replace(",", "."));

            matriculaService.lancarExame(selecionada.getIdMatricula(), exame);
            Alerta.info("Exame lançado!");
            carregarMatriculas();
        } catch (NumberFormatException e) {
            Alerta.erro("Digite um número válido no exame.");
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }
}
