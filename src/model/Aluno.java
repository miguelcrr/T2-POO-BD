package model;

import java.time.LocalDate;

public class Aluno extends Pessoa {

    private int idAluno;
    private String ra;
    private LocalDate dataNascimento;
    private int idCurso;
    private String nomeCurso; // só para mostrar na tabela
    private String status = "Ativo";

    @Override
    public String getIdentificacao() {
        return ra;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public void setIdAluno(int idAluno) {
        this.idAluno = idAluno;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        if (ra == null || ra.trim().isEmpty()) {
            throw new IllegalArgumentException("RA é obrigatório.");
        }
        this.ra = ra.trim();
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento inválida.");
        }
        this.dataNascimento = dataNascimento;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (!"Ativo".equals(status) && !"Trancado".equals(status) && !"Formado".equals(status)) {
            throw new IllegalArgumentException("Status deve ser Ativo, Trancado ou Formado.");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return ra + " - " + getNome();
    }
}
