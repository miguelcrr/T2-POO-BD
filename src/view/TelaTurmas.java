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
import model.Disciplina;
import model.Professor;
import model.Turma;
import service.CadastroService;
import service.NegocioException;

public class TelaTurmas extends BorderPane {

    private CadastroService service = new CadastroService();
    private TableView<Turma> tabela = new TableView<>();
    private ComboBox<Disciplina> cbDisciplina = new ComboBox<>();
    private ComboBox<Professor> cbProfessor = new ComboBox<>();
    private TextField txtSemestre = new TextField();
    private TextField txtVagas = new TextField();
    private TextField txtAulas = new TextField();
    private Turma selecionada = null;

    public TelaTurmas() {
        setPadding(new Insets(10));

        addColuna("ID", "idTurma");
        addColuna("Disciplina", "nomeDisciplina");
        addColuna("Professor", "nomeProfessor");
        addColuna("Semestre", "semestre");
        addColuna("Vagas", "vagas");
        addColuna("Matriculados", "matriculados");
        addColuna("Aulas", "totalAulas");
        // ao clicar numa linha da tabela, joga os dados no formulário
        tabela.setOnMouseClicked(e -> {
            if (tabela.getSelectionModel().getSelectedItem() != null) {
                preencher(tabela.getSelectionModel().getSelectedItem());
            }
        });

        txtSemestre.setPromptText("ex.: 2026.2");

        Button btnNovo = new Button("Novo");
        Button btnSalvar = new Button("Salvar");
        Button btnExcluir = new Button("Excluir");
        btnNovo.setOnAction(e -> limpar());
        btnSalvar.setOnAction(e -> salvar());
        btnExcluir.setOnAction(e -> excluir());

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(0, 0, 0, 10));
        form.addRow(0, new Label("Disciplina:"), cbDisciplina);
        form.addRow(1, new Label("Professor:"), cbProfessor);
        form.addRow(2, new Label("Semestre:"), txtSemestre);
        form.addRow(3, new Label("Vagas:"), txtVagas);
        form.addRow(4, new Label("Total de aulas:"), txtAulas);
        form.add(new HBox(8, btnNovo, btnSalvar, btnExcluir), 0, 5, 2, 1);

        setCenter(tabela);
        setRight(form);
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Turma, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    public void carregar() {
        try {
            tabela.setItems(FXCollections.observableArrayList(service.listarTurmas()));
            cbDisciplina.setItems(FXCollections.observableArrayList(service.listarDisciplinas()));
            cbProfessor.setItems(FXCollections.observableArrayList(service.listarProfessores()));
            limpar();
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void preencher(Turma t) {
        selecionada = t;
        txtSemestre.setText(t.getSemestre());
        txtVagas.setText(String.valueOf(t.getVagas()));
        txtAulas.setText(String.valueOf(t.getTotalAulas()));
        for (Disciplina d : cbDisciplina.getItems()) {
            if (d.getIdDisciplina() == t.getIdDisciplina()) {
                cbDisciplina.setValue(d);
            }
        }
        for (Professor p : cbProfessor.getItems()) {
            if (p.getIdProfessor() == t.getIdProfessor()) {
                cbProfessor.setValue(p);
            }
        }
    }

    private void limpar() {
        selecionada = null;
        cbDisciplina.setValue(null);
        cbProfessor.setValue(null);
        txtSemestre.clear();
        txtVagas.setText("40");
        txtAulas.setText("40");
        tabela.getSelectionModel().clearSelection();
    }

    private void salvar() {
        try {
            if (cbDisciplina.getValue() == null || cbProfessor.getValue() == null) {
                Alerta.erro("Escolha a disciplina e o professor.");
                return;
            }
            Turma t = new Turma();
            if (selecionada != null) {
                t.setIdTurma(selecionada.getIdTurma());
            }
            t.setIdDisciplina(cbDisciplina.getValue().getIdDisciplina());
            t.setIdProfessor(cbProfessor.getValue().getIdProfessor());
            t.setSemestre(txtSemestre.getText());
            t.setVagas(Integer.parseInt(txtVagas.getText().trim()));
            t.setTotalAulas(Integer.parseInt(txtAulas.getText().trim()));

            service.salvarTurma(t);
            Alerta.info("Turma salva!");
            carregar();
        } catch (NumberFormatException e) {
            Alerta.erro("Vagas e total de aulas devem ser números inteiros.");
        } catch (IllegalArgumentException | NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void excluir() {
        if (selecionada == null) {
            Alerta.erro("Selecione uma turma na tabela.");
            return;
        }
        if (Alerta.confirmar("Excluir a turma #" + selecionada.getIdTurma() + "?")) {
            try {
                service.excluirTurma(selecionada.getIdTurma());
                carregar();
            } catch (NegocioException e) {
                Alerta.erro(e.getMessage());
            }
        }
    }
}
