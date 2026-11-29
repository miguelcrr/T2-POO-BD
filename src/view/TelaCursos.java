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
import service.CadastroService;
import service.NegocioException;

public class TelaCursos extends BorderPane {

    private CadastroService service = new CadastroService();
    private TableView<Curso> tabela = new TableView<>();
    private TextField txtNome = new TextField();
    private TextField txtCarga = new TextField();
    private ComboBox<String> cbTurno = new ComboBox<>(
            FXCollections.observableArrayList("Matutino", "Vespertino", "Noturno"));
    private Curso selecionado = null;

    public TelaCursos() {
        setPadding(new Insets(10));

        addColuna("ID", "idCurso");
        addColuna("Nome", "nome");
        addColuna("Carga horária", "cargaHorariaTotal");
        addColuna("Turno", "turno");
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
        form.addRow(0, new Label("Nome:"), txtNome);
        form.addRow(1, new Label("Carga horária:"), txtCarga);
        form.addRow(2, new Label("Turno:"), cbTurno);
        form.add(new HBox(8, btnNovo, btnSalvar, btnExcluir), 0, 3, 2, 1);

        setCenter(tabela);
        setRight(form);
        limpar();
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Curso, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    public void carregar() {
        try {
            tabela.setItems(FXCollections.observableArrayList(service.listarCursos()));
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void preencher(Curso c) {
        selecionado = c;
        txtNome.setText(c.getNome());
        txtCarga.setText(String.valueOf(c.getCargaHorariaTotal()));
        cbTurno.setValue(c.getTurno());
    }

    private void limpar() {
        selecionado = null;
        txtNome.clear();
        txtCarga.clear();
        cbTurno.setValue("Noturno");
        tabela.getSelectionModel().clearSelection();
    }

    private void salvar() {
        try {
            Curso c = new Curso();
            if (selecionado != null) {
                c.setIdCurso(selecionado.getIdCurso());
            }
            c.setNome(txtNome.getText());
            c.setCargaHorariaTotal(Integer.parseInt(txtCarga.getText().trim()));
            c.setTurno(cbTurno.getValue());

            service.salvarCurso(c);
            Alerta.info("Curso salvo!");
            carregar();
            limpar();
        } catch (NumberFormatException e) {
            Alerta.erro("Carga horária deve ser um número inteiro.");
        } catch (IllegalArgumentException | NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void excluir() {
        if (selecionado == null) {
            Alerta.erro("Selecione um curso na tabela.");
            return;
        }
        if (Alerta.confirmar("Excluir o curso " + selecionado.getNome() + "?")) {
            try {
                service.excluirCurso(selecionado.getIdCurso());
                carregar();
                limpar();
            } catch (NegocioException e) {
                Alerta.erro(e.getMessage());
            }
        }
    }
}
