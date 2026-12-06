package model;

public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descrição obrigatória.");
        this.descricao = descricao.trim();
        this.nota = -1; // -1 indica que a avaliação ainda não recebeu nota.
    }

    public double getNota() { return nota; }
    public String getDescricao() { return descricao; }

    public void atribuirNota(double valor) {
        if (valor < 0 || valor > 10) throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        this.nota = valor;
    }

    @Override
    public String toString() {
        return descricao + ": " + (nota < 0 ? "Pendente" : nota);
    }
}
