package br.fiap.games.polido.model;

import java.util.Objects;

public class Jogo {
    private Integer id;
    private String titulo;
    private String genero;
    private String plataforma;
    private String status;
    private Integer AnoLancamento;
    private Integer nota;
    private Integer skill_needed;


    public Jogo() {}

    public Jogo(Integer id, String titulo, String genero, String plataforma, String status, Integer anoLancamento, Integer nota, Integer skill_needed) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.status = status;
        this.AnoLancamento = anoLancamento;
        this.nota = nota;
        this.skill_needed = skill_needed;
    }

    public Jogo(String titulo, String genero, String plataforma, String status, Integer anoLancamento, Integer nota, Integer skill_needed) {
        this(null, titulo, genero, plataforma, status, anoLancamento, nota, skill_needed);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getAnoLancamento() {
        return AnoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        AnoLancamento = anoLancamento;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public Integer getSkill_needed() {
        return skill_needed;
    }

    public void setSkill_needed(Integer skill_needed) {
        this.skill_needed = skill_needed;
    }

    @Override
    public String toString() {
        return "Jogo{id=" + id + ", Titulo='" + titulo + '\'' +
                ", Gênero=" + genero + ", Plataforma='" + plataforma + '\'' +
                ", Skill Necessária=" + skill_needed + ", Nota='" + nota + '\'' +
                ", Status=" + status + ", Ano Lançamento='" + AnoLancamento + '\'' +'}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Jogo)) return false;
        Jogo jogo = (Jogo) o;
        return Objects.equals(id, jogo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
