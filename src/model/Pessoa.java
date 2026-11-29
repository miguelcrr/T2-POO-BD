package model;

import util.Validador;

// Classe abstrata: Aluno e Professor herdam dela
public abstract class Pessoa {

    private String nome;
    private String cpf;
    private String email;

    // Polimorfismo: aluno devolve o RA, professor devolve titulação + nome
    public abstract String getIdentificacao();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (Validador.vazio(nome)) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (!Validador.cpfValido(cpf)) {
            throw new IllegalArgumentException("CPF inválido: " + cpf);
        }
        this.cpf = cpf.replaceAll("[^0-9]", ""); // guarda só os números
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!Validador.emailValido(email)) {
            throw new IllegalArgumentException("E-mail inválido: " + email);
        }
        this.email = email.trim().toLowerCase();
    }
}
