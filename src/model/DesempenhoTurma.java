package model;

// Uma linha da view vw_desempenho_turma
public class DesempenhoTurma {

    private int idTurma;
    private String semestre;
    private String disciplina;
    private int matriculados;
    private Double mediaTurma;
    private Double maiorNota;
    private Double menorNota;
    private Double percentualAprovados;
    private Double percentualReprovados;

    public DesempenhoTurma(int idTurma, String semestre, String disciplina, int matriculados,
                           Double mediaTurma, Double maiorNota, Double menorNota,
                           Double percentualAprovados, Double percentualReprovados) {
        this.idTurma = idTurma;
        this.semestre = semestre;
        this.disciplina = disciplina;
        this.matriculados = matriculados;
        this.mediaTurma = mediaTurma;
        this.maiorNota = maiorNota;
        this.menorNota = menorNota;
        this.percentualAprovados = percentualAprovados;
        this.percentualReprovados = percentualReprovados;
    }

    public int getIdTurma() { return idTurma; }
    public String getSemestre() { return semestre; }
    public String getDisciplina() { return disciplina; }
    public int getMatriculados() { return matriculados; }
    public Double getMediaTurma() { return mediaTurma; }
    public Double getMaiorNota() { return maiorNota; }
    public Double getMenorNota() { return menorNota; }
    public Double getPercentualAprovados() { return percentualAprovados; }
    public Double getPercentualReprovados() { return percentualReprovados; }
}
