package model;

public class Curso {

    private int idCurso;
    private String nome;
    private int cargaHorariaTotal;
    private String turno = "Noturno";

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do curso é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public int getCargaHorariaTotal() {
        return cargaHorariaTotal;
    }

    public void setCargaHorariaTotal(int cargaHorariaTotal) {
        if (cargaHorariaTotal <= 0) {
            throw new IllegalArgumentException("Carga horária deve ser maior que zero.");
        }
        this.cargaHorariaTotal = cargaHorariaTotal;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        if (!"Matutino".equals(turno) && !"Vespertino".equals(turno) && !"Noturno".equals(turno)) {
            throw new IllegalArgumentException("Turno deve ser Matutino, Vespertino ou Noturno.");
        }
        this.turno = turno;
    }

    @Override
    public String toString() {
        return nome;
    }
}
