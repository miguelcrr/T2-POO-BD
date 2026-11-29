package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Aluno;
import model.Matricula;
import model.Turma;
import service.CadastroService;
import service.MatriculaService;
import service.NegocioException;

// Tela para matricular o aluno e ver o histórico dele
public class TelaMatricula extends BorderPane {

    private CadastroService cadastroService = new CadastroService();
    private MatriculaService matriculaService = new MatriculaService();

    private ComboBox<Aluno> cbAluno = new ComboBox<>();
    private ComboBox<Turma> cbTurma = new ComboBox<>();
    private TableView<Matricula> tabela = new TableView<>();

    public TelaMatricula() {
        setPadding(new Insets(10));

        cbAluno.setPrefWidth(300);
        cbTurma.setPrefWidth(350);
        cbAluno.setOnAction(e -> carregarHistorico());

        Button btnMatricular = new Button("Matricular");
        btnMatricular.setOnAction(e -> matricular());

        addColuna("Semestre", "semestre");
        addColuna("Disciplina", "disciplina");
        addColuna("N1", "n1");
        addColuna("N2", "n2");
        addColuna("Exame", "exame");
        addColuna("Média final", "mediaFinal");
        addColuna("Faltas", "faltas");
        addColuna("Frequência %", "frequencia");
        addColuna("Situação", "situacao");

        VBox topo = new VBox(10,
                new HBox(8, new Label("Aluno:"), cbAluno),
                new HBox(8, new Label("Turma:"), cbTurma, btnMatricular),
                new Label("Histórico do aluno:"));
        topo.setPadding(new Insets(0, 0, 10, 0));

        setTop(topo);
        setCenter(tabela);

        carregarCombos();
    }

    private void addColuna(String titulo, String atributo) {
        TableColumn<Matricula, Object> col = new TableColumn<>(titulo);
        col.setCellValueFactory(new PropertyValueFactory<>(atributo));
        tabela.getColumns().add(col);
    }

    private void carregarCombos() {
        try {
            cbAluno.setItems(FXCollections.observableArrayList(cadastroService.listarAlunos()));
            cbTurma.setItems(FXCollections.observableArrayList(cadastroService.listarTurmas()));
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    private void carregarHistorico() {
        if (cbAluno.getValue() == null) {
            return;
        }
        try {
            int idAluno = cbAluno.getValue().getIdAluno();
            tabela.setItems(FXCollections.observableArrayList(matriculaService.historico(idAluno)));
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }

    // A procedure sp_matricular_aluno confere status, vagas e pré-requisito.
    // Se alguma regra falhar, a mensagem do banco aparece no alerta.
    private void matricular() {
        if (cbAluno.getValue() == null || cbTurma.getValue() == null) {
            Alerta.erro("Escolha o aluno e a turma.");
            return;
        }
        try {
            matriculaService.matricular(cbAluno.getValue().getIdAluno(), cbTurma.getValue().getIdTurma());
            Alerta.info("Matrícula realizada!");
            carregarHistorico();
        } catch (NegocioException e) {
            Alerta.erro(e.getMessage());
        }
    }
}
