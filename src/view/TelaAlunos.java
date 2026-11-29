package view;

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
import model.Aluno;
import model.Curso;
import service.CadastroService;
import service.NegocioException;

public class TelaAlunos extends BorderPane {

    private CadastroService service = new CadastroService();
    private TableView<Aluno> tabela = new TableView<>();
    private TextField txtRa = new TextField();
    private TextField txtNome = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtEmail = new TextField();
    private DatePicker dpNascimento = new DatePicker();
    private ComboBox<Curso> cbCurso = new ComboBox<>();
    private ComboBox<String> cbStatus = new ComboBox<>(
            FXCollections.observableArrayList("Ativo", "Trancado", "Formado"));
    private Aluno selecionado = null;

    public TelaAlunos() {
        setPadding(new Insets(10));

        addColuna("ID", "idAluno");
        addColuna("RA", "identificacao"); // getIdentificacao() do aluno devolve o RA
        addColuna("Nome", "nome");
        addColuna("CPF", "cpf");
        addColuna("E-mail", "email");
        addColuna("Curso", "nomeCurso");
        addColuna("Status", "status");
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
        form.addRow(0, new Label("RA:"), txtRa);
        form.addRow(1, new Label("Nome:"), txtNome);
        form.addRow(2, new Label("CPF:"), txtCpf);
        form.addRow(3, new Label("E-mail:"), txtEmail);
        form.addRow(4, new Label("Nascimento:"), dpNascimento);
        form.addRow(5, new Label("Curso:"), cbCurso);
        form.addRow(6, new Label("Status:"), cbStatus);
        form.add(new HBox(8, btnNovo, btnSalvar, btnExcluir), 0, 7, 2, 1);

        setCenter(tabela);
        setRight(form);
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Aluno, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    public void carregar() {
        try {
            tabela.setItems(FXCollections.observableArrayList(service.listarAlunos()));
            cbCurso.setItems(FXCollections.observableArrayList(service.listarCursos()));
            limpar();
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void preencher(Aluno a) {
        selecionado = a;
        txtRa.setText(a.getRa());
        txtNome.setText(a.getNome());
        txtCpf.setText(a.getCpf());
        txtEmail.setText(a.getEmail());
        dpNascimento.setValue(a.getDataNascimento());
        cbStatus.setValue(a.getStatus());
        for (Curso c : cbCurso.getItems()) {
            if (c.getIdCurso() == a.getIdCurso()) {
                cbCurso.setValue(c);
            }
        }
    }

    private void limpar() {
        selecionado = null;
        txtRa.clear();
        txtNome.clear();
        txtCpf.clear();
        txtEmail.clear();
        dpNascimento.setValue(null);
        cbCurso.setValue(null);
        cbStatus.setValue("Ativo");
        tabela.getSelectionModel().clearSelection();
    }

    private void salvar() {
        try {
            if (cbCurso.getValue() == null) {
                Alerta.erro("Escolha o curso.");
                return;
            }
            Aluno a = new Aluno();
            if (selecionado != null) {
                a.setIdAluno(selecionado.getIdAluno());
            }
            a.setRa(txtRa.getText());
            a.setNome(txtNome.getText());
            a.setCpf(txtCpf.getText());
            a.setEmail(txtEmail.getText());
            a.setDataNascimento(dpNascimento.getValue());
            a.setIdCurso(cbCurso.getValue().getIdCurso());
            a.setStatus(cbStatus.getValue());

            service.salvarAluno(a);
            Alerta.info("Aluno salvo!");
            carregar();
        } catch (IllegalArgumentException | NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void excluir() {
        if (selecionado == null) {
            Alerta.erro("Selecione um aluno na tabela.");
            return;
        }
        if (Alerta.confirmar("Excluir o aluno " + selecionado.getNome() + "?")) {
            try {
                service.excluirAluno(selecionado.getIdAluno());
                carregar();
            } catch (NegocioException e) {
                Alerta.erro(e.getMessage());
            }
        }
    }
}
