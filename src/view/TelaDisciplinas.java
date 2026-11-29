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
import model.Curso;
import model.Disciplina;
import service.CadastroService;
import service.NegocioException;

public class TelaDisciplinas extends BorderPane {

    private CadastroService service = new CadastroService();
    private TableView<Disciplina> tabela = new TableView<>();
    private ComboBox<Curso> cbCurso = new ComboBox<>();
    private TextField txtNome = new TextField();
    private TextField txtCarga = new TextField();
    private TextField txtPeriodo = new TextField();
    private Disciplina selecionada = null;

    public TelaDisciplinas() {
        setPadding(new Insets(10));

        addColuna("ID", "idDisciplina");
        addColuna("Nome", "nome");
        addColuna("Curso", "nomeCurso");
        addColuna("CH", "cargaHoraria");
        addColuna("Período", "periodo");
        // ao clicar numa linha da tabela, joga os dados no formulário
        tabela.setOnMouseClicked(e -> {
            if (tabela.getSelectionModel().getSelectedItem() != null) {
                preencher(tabela.getSelectionModel().getSelectedItem());
            }
        });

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
        form.addRow(0, new Label("Curso:"), cbCurso);
        form.addRow(1, new Label("Nome:"), txtNome);
        form.addRow(2, new Label("Carga horária:"), txtCarga);
        form.addRow(3, new Label("Período:"), txtPeriodo);
        form.add(new HBox(8, btnNovo, btnSalvar, btnExcluir), 0, 4, 2, 1);

        setCenter(tabela);
        setRight(form);
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Disciplina, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    public void carregar() {
        try {
            tabela.setItems(FXCollections.observableArrayList(service.listarDisciplinas()));
            cbCurso.setItems(FXCollections.observableArrayList(service.listarCursos()));
            limpar();
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void preencher(Disciplina d) {
        selecionada = d;
        txtNome.setText(d.getNome());
        txtCarga.setText(String.valueOf(d.getCargaHoraria()));
        txtPeriodo.setText(String.valueOf(d.getPeriodo()));
        for (Curso c : cbCurso.getItems()) {
            if (c.getIdCurso() == d.getIdCurso()) {
                cbCurso.setValue(c);
            }
        }
    }

    private void limpar() {
        selecionada = null;
        cbCurso.setValue(null);
        txtNome.clear();
        txtCarga.clear();
        txtPeriodo.setText("1");
        tabela.getSelectionModel().clearSelection();
    }

    private void salvar() {
        try {
            if (cbCurso.getValue() == null) {
                Alerta.erro("Escolha o curso.");
                return;
            }
            Disciplina d = new Disciplina();
            if (selecionada != null) {
                d.setIdDisciplina(selecionada.getIdDisciplina());
            }
            d.setIdCurso(cbCurso.getValue().getIdCurso());
            d.setNome(txtNome.getText());
            d.setCargaHoraria(Integer.parseInt(txtCarga.getText().trim()));
            d.setPeriodo(Integer.parseInt(txtPeriodo.getText().trim()));

            service.salvarDisciplina(d);
            Alerta.info("Disciplina salva!");
            carregar();
        } catch (NumberFormatException e) {
            Alerta.erro("Carga horária e período devem ser números inteiros.");
        } catch (IllegalArgumentException | NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void excluir() {
        if (selecionada == null) {
            Alerta.erro("Selecione uma disciplina na tabela.");
            return;
        }
        if (Alerta.confirmar("Excluir a disciplina " + selecionada.getNome() + "?")) {
            try {
                service.excluirDisciplina(selecionada.getIdDisciplina());
                carregar();
            } catch (NegocioException e) {
                Alerta.erro(e.getMessage());
            }
        }
    }
}
