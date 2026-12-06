package model;

public class Administrador extends Usuario {
    private String setor;

    public Administrador(String nome, String setor, String login, String senha) {
        super(nome, login, senha);
        if (setor == null || setor.isBlank()) throw new IllegalArgumentException("Setor obrigatório.");
        this.setor = setor.trim();
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return super.autenticar(login, senha);
    }

    @Override
    public String gerarRelatorio() {
        return "ADMINISTRADOR\nNome: " + getNome() + "\nSetor: " + setor;
    }
}
