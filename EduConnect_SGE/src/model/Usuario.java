package model;

public abstract class Usuario implements Autenticacao {
    private String nome;
    private String login;
    private String senha;

    public Usuario(String nome, String login, String senha) {
        setNome(nome);
        setLogin(login);
        setSenha(senha);
    }

    public String getNome() { return nome; }
    public String getLogin() { return login; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório.");
        this.nome = nome.trim();
    }
    private void setLogin(String login) {
        if (login == null || login.isBlank()) throw new IllegalArgumentException("Login obrigatório.");
        this.login = login.trim();
    }
    private void setSenha(String senha) {
        if (senha == null || senha.isBlank()) throw new IllegalArgumentException("Senha obrigatória.");
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    public abstract String gerarRelatorio();
}
