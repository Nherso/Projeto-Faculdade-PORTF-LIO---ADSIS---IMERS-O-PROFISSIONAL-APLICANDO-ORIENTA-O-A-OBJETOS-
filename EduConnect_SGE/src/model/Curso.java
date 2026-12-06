package model;

public class Curso {
    private String nome;
    private String codigo;
    private int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome do curso obrigatório.");
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código obrigatório.");
        if (cargaHoraria <= 0) throw new IllegalArgumentException("Carga horária deve ser positiva.");
        this.nome = nome.trim();
        this.codigo = codigo.trim();
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }

    public String detalharCurso() {
        return "Curso: " + nome + "\nCódigo: " + codigo + "\nCarga horária: " + cargaHoraria + " horas";
    }

    public String gerarRelatorio() { return detalharCurso(); }
    @Override
    public String toString() { return nome + " (" + codigo + ")"; }
}
