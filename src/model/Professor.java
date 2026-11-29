package model;

import java.time.LocalDate;

public class Professor extends Pessoa {

    private int idProfessor;
    private String titulacao = "Especialista";
    private LocalDate dataAdmissao;

    @Override
    public String getIdentificacao() {
        return titulacao + " " + getNome();
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public String getTitulacao() {
        return titulacao;
    }

    public void setTitulacao(String titulacao) {
        if (!"Graduado".equals(titulacao) && !"Especialista".equals(titulacao)
                && !"Mestre".equals(titulacao) && !"Doutor".equals(titulacao)) {
            throw new IllegalArgumentException("Titulação inválida.");
        }
        this.titulacao = titulacao;
    }

    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(LocalDate dataAdmissao) {
        if (dataAdmissao == null) {
            throw new IllegalArgumentException("Data de admissão é obrigatória.");
        }
        this.dataAdmissao = dataAdmissao;
    }

    @Override
    public String toString() {
        return getIdentificacao();
    }
}
