package view;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Janela principal com o menu do sistema
public class App extends Application {

    private BorderPane raiz;

    @Override
    public void start(Stage stage) {
        raiz = new BorderPane();

        Label titulo = new Label("SGA - FASTECH");
        titulo.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        Button btnCadastros = criarBotao("1. Cadastros");
        Button btnMatricula = criarBotao("2. Matricular aluno");
        Button btnNotas = criarBotao("3. Lançar notas / exame");
        Button btnRelatorios = criarBotao("4. Relatórios de turmas");
        Button btnSair = criarBotao("5. Sair");

        btnCadastros.setOnAction(e -> raiz.setCenter(new TelaCadastros()));
        btnMatricula.setOnAction(e -> raiz.setCenter(new TelaMatricula()));
        btnNotas.setOnAction(e -> raiz.setCenter(new TelaNotas()));
        btnRelatorios.setOnAction(e -> raiz.setCenter(new TelaRelatorios()));
        btnSair.setOnAction(e -> {
            if (Alerta.confirmar("Deseja sair do sistema?")) {
                Platform.exit();
            }
        });

        VBox menu = new VBox(10, titulo, btnCadastros, btnMatricula, btnNotas, btnRelatorios, btnSair);
        menu.setPadding(new Insets(15));
        menu.setStyle("-fx-background-color: #2c3e50;");

        Label boasVindas = new Label("Sistema de Gestão Acadêmica\nEscolha uma opção no menu ao lado.");
        boasVindas.setStyle("-fx-font-size: 16px;");

        raiz.setLeft(menu);
        raiz.setCenter(boasVindas);

        stage.setTitle("SGA - Sistema de Gestão Acadêmica");
        stage.setScene(new Scene(raiz, 1150, 650));
        stage.show();
    }

    private Button criarBotao(String texto) {
        Button b = new Button(texto);
        b.setPrefWidth(200);
        return b;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
