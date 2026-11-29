package util;

public class Validador {

    // Confere os dois dígitos verificadores do CPF
    public static boolean cpfValido(String cpf) {
        if (cpf == null) {
            return false;
        }
        cpf = cpf.replaceAll("[^0-9]", "");
        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int soma = 0;
        for (int i = 0; i < 9; i++) {
            soma += (cpf.charAt(i) - '0') * (10 - i);
        }
        int dig1 = (soma * 10) % 11;
        if (dig1 == 10) dig1 = 0;

        soma = 0;
        for (int i = 0; i < 10; i++) {
            soma += (cpf.charAt(i) - '0') * (11 - i);
        }
        int dig2 = (soma * 10) % 11;
        if (dig2 == 10) dig2 = 0;

        return dig1 == cpf.charAt(9) - '0' && dig2 == cpf.charAt(10) - '0';
    }

    public static boolean emailValido(String email) {
        return email != null && email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    }

    public static boolean vazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
