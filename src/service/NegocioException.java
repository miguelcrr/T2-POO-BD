package service;

// Exceção que levamos até a tela para mostrar a mensagem ao usuário
public class NegocioException extends Exception {

    public NegocioException(String mensagem) {
        super(mensagem);
    }
}
