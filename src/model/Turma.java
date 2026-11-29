package model;

public class Turma {

    private int idTurma;
    private int idDisciplina;
    private String nomeDisciplina;
    private int idProfessor;
    private String nomeProfessor;
    private String semestre;
    private int vagas = 40;
    private int totalAulas = 40;
    private int matriculados;

    public int getIdTurma() {
        return idTurma;
    }

    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNomeDisciplina() {
        return nomeDisciplina;
    }

    public void setNomeDisciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public String getNomeProfessor() {
        return nomeProfessor;
    }

    public void setNomeProfessor(String nomeProfessor) {
        this.nomeProfessor = nomeProfessor;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        if (semestre == null || !semestre.trim().matches("\\d{4}\\.[12]")) {
            throw new IllegalArgumentException("Semestre deve estar no formato 2026.2");
        }
        this.semestre = semestre.trim();
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        if (vagas <= 0) {
            throw new IllegalArgumentException("Vagas deve ser maior que zero.");
        }
        this.vagas = vagas;
    }

    public int getTotalAulas() {
        return totalAulas;
    }

    public void setTotalAulas(int totalAulas) {
        if (totalAulas <= 0) {
            throw new IllegalArgumentException("Total de aulas deve ser maior que zero.");
        }
        this.totalAulas = totalAulas;
    }

    public int getMatriculados() {
        return matriculados;
    }

    public void setMatriculados(int matriculados) {
        this.matriculados = matriculados;
    }

    @Override
    public String toString() {
        return "#" + idTurma + " " + nomeDisciplina + " (" + semestre + ") " + matriculados + "/" + vagas;
    }
}
