package view;

import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import model.Professor;
import service.CadastroService;
import service.NegocioException;

public class TelaProfessores extends BorderPane {

    private CadastroService service = new CadastroService();
    private TableView<Professor> tabela = new TableView<>();
    private TextField txtNome = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtEmail = new TextField();
    private ComboBox<String> cbTitulacao = new ComboBox<>(
            FXCollections.observableArrayList("Graduado", "Especialista", "Mestre", "Doutor"));
    private DatePicker dpAdmissao = new DatePicker();
    private Professor selecionado = null;

    public TelaProfessores() {
        setPadding(new Insets(10));

        addColuna("ID", "idProfessor");
        addColuna("Identificação", "identificacao"); // usa o getIdentificacao() (polimorfismo)
        addColuna("CPF", "cpf");
        addColuna("E-mail", "email");
        addColuna("Admissão", "dataAdmissao");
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
        form.addRow(1, new Label("CPF:"), txtCpf);
        form.addRow(2, new Label("E-mail:"), txtEmail);
        form.addRow(3, new Label("Titulação:"), cbTitulacao);
        form.addRow(4, new Label("Admissão:"), dpAdmissao);
        form.add(new HBox(8, btnNovo, btnSalvar, btnExcluir), 0, 5, 2, 1);

        setCenter(tabela);
        setRight(form);
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Professor, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    public void carregar() {
        try {
            tabela.setItems(FXCollections.observableArrayList(service.listarProfessores()));
            limpar();
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void preencher(Professor p) {
        selecionado = p;
        txtNome.setText(p.getNome());
        txtCpf.setText(p.getCpf());
        txtEmail.setText(p.getEmail());
        cbTitulacao.setValue(p.getTitulacao());
        dpAdmissao.setValue(p.getDataAdmissao());
    }

    private void limpar() {
        selecionado = null;
        txtNome.clear();
        txtCpf.clear();
        txtEmail.clear();
        cbTitulacao.setValue("Especialista");
        dpAdmissao.setValue(LocalDate.now());
        tabela.getSelectionModel().clearSelection();
    }

    private void salvar() {
        try {
            Professor p = new Professor();
            if (selecionado != null) {
                p.setIdProfessor(selecionado.getIdProfessor());
            }
            p.setNome(txtNome.getText());
            p.setCpf(txtCpf.getText());
            p.setEmail(txtEmail.getText());
            p.setTitulacao(cbTitulacao.getValue());
            p.setDataAdmissao(dpAdmissao.getValue());

            service.salvarProfessor(p);
            Alerta.info("Professor salvo!");
            carregar();
        } catch (IllegalArgumentException | NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void excluir() {
        if (selecionado == null) {
            Alerta.erro("Selecione um professor na tabela.");
            return;
        }
        if (Alerta.confirmar("Excluir o professor " + selecionado.getNome() + "?")) {
            try {
                service.excluirProfessor(selecionado.getIdProfessor());
                carregar();
            } catch (NegocioException e) {
                Alerta.erro(e.getMessage());
            }
        }
    }
}
