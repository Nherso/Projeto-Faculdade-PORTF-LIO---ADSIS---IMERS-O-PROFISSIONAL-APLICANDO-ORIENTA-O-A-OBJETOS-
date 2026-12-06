package model;

public class Professor extends Usuario {
    private String especialidade;
    private String registro;

    public Professor(String nome, String especialidade, String registro, String login, String senha) {
        super(nome, login, senha);
        if (especialidade == null || especialidade.isBlank()) throw new IllegalArgumentException("Especialidade obrigatória.");
        if (registro == null || registro.isBlank()) throw new IllegalArgumentException("Registro obrigatório.");
        this.especialidade = especialidade.trim();
        this.registro = registro.trim();
    }

    public String getEspecialidade() { return especialidade; }
    public String getRegistro() { return registro; }

    @Override
    public boolean autenticar(String login, String senha) {
        return super.autenticar(login, senha);
    }

    @Override
    public String gerarRelatorio() {
        return "PROFESSOR\nNome: " + getNome() + "\nEspecialidade: " + especialidade + "\nRegistro: " + registro;
    }

    @Override
    public String toString() { return getNome() + " (" + registro + ")"; }
}
