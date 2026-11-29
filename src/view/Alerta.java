package view;

import java.util.Optional;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

// Métodos prontos para mostrar mensagens
public class Alerta {

    public static void erro(String mensagem) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Erro");
        a.setHeaderText(null);
        a.setContentText(mensagem);
        a.showAndWait();
    }

    public static void info(String mensagem) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Aviso");
        a.setHeaderText(null);
        a.setContentText(mensagem);
        a.showAndWait();
    }

    public static boolean confirmar(String mensagem) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, mensagem, ButtonType.YES, ButtonType.NO);
        a.setTitle("Confirmação");
        a.setHeaderText(null);
        Optional<ButtonType> resposta = a.showAndWait();
        return resposta.isPresent() && resposta.get() == ButtonType.YES;
    }
}
