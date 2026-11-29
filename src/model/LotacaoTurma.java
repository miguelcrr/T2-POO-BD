package model;

// Uma linha da view vw_turmas_lotacao
public class LotacaoTurma {

    private int idTurma;
    private String semestre;
    private String disciplina;
    private String professor;
    private int vagas;
    private int matriculados;
    private int vagasRestantes;
    private double percentualOcupacao;

    public LotacaoTurma(int idTurma, String semestre, String disciplina, String professor,
                        int vagas, int matriculados, int vagasRestantes, double percentualOcupacao) {
        this.idTurma = idTurma;
        this.semestre = semestre;
        this.disciplina = disciplina;
        this.professor = professor;
        this.vagas = vagas;
        this.matriculados = matriculados;
        this.vagasRestantes = vagasRestantes;
        this.percentualOcupacao = percentualOcupacao;
    }

    public int getIdTurma() { return idTurma; }
    public String getSemestre() { return semestre; }
    public String getDisciplina() { return disciplina; }
    public String getProfessor() { return professor; }
    public int getVagas() { return vagas; }
    public int getMatriculados() { return matriculados; }
    public int getVagasRestantes() { return vagasRestantes; }
    public double getPercentualOcupacao() { return percentualOcupacao; }
}
