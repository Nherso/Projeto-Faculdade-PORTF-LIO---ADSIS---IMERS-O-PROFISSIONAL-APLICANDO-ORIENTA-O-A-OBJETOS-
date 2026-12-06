package ui;

import model.*;
import service.GestaoService;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final GestaoService service;
    private final Scanner sc = new Scanner(System.in);

    public Menu(GestaoService service) { this.service = service; }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n===== EDUCONNECT - SISTEMA DE GESTÃO EDUCACIONAL =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Cadastrar professor");
            System.out.println("3 - Cadastrar curso");
            System.out.println("4 - Criar turma");
            System.out.println("5 - Matricular aluno em turma");
            System.out.println("6 - Remover aluno de turma");
            System.out.println("7 - Registrar avaliação");
            System.out.println("8 - Exibir resumo das turmas");
            System.out.println("9 - Gerar relatórios gerais");
            System.out.println("10 - Testar autenticação");
            System.out.println("0 - Sair");
            opcao = lerInt("Escolha: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarAluno();
                    case 2 -> cadastrarProfessor();
                    case 3 -> cadastrarCurso();
                    case 4 -> criarTurma();
                    case 5 -> service.matricularAluno(ler("Código da turma: "), ler("Matrícula do aluno: "));
                    case 6 -> service.removerAluno(ler("Código da turma: "), ler("Matrícula do aluno: "));
                    case 7 -> registrarAvaliacao();
                    case 8 -> service.listarTurmas().forEach(t -> System.out.println("\n" + t.resumo()));
                    case 9 -> service.relatoriosGerais().forEach(r -> System.out.println("\n--------------------\n" + r));
                    case 10 -> testarAutenticacao();
                    case 0 -> System.out.println("Sistema encerrado.");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Não foi possível concluir: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocorreu um erro. Confira os dados informados.");
            }
        } while (opcao != 0);
    }

    private void cadastrarAluno() {
        String nome = ler("Nome: ");
        String matricula = ler("Matrícula: ");
        Curso curso = service.buscarCurso(ler("Código do curso: "));
        Aluno a = new Aluno(nome, matricula, curso, ler("Login: "), ler("Senha: "));
        service.cadastrarAluno(a);
        System.out.println("Aluno cadastrado com sucesso.");
    }

    private void cadastrarProfessor() {
        Professor p = new Professor(ler("Nome: "), ler("Especialidade: "), ler("Registro: "),
            ler("Login: "), ler("Senha: "));
        service.cadastrarProfessor(p);
        System.out.println("Professor cadastrado com sucesso.");
    }

    private void cadastrarCurso() {
        String nome = ler("Nome do curso: ");
        String codigo = ler("Código: ");
        int carga = lerInt("Carga horária: ");
        int tipo = lerInt("1 - Presencial | 2 - EAD: ");
        Curso curso;
        if (tipo == 1) curso = new CursoPresencial(nome, codigo, carga, ler("Sala de aula: "));
        else if (tipo == 2) curso = new CursoEAD(nome, codigo, carga, ler("Plataforma virtual: "));
        else throw new IllegalArgumentException("Modalidade inválida.");
        service.cadastrarCurso(curso);
        System.out.println("Curso cadastrado com sucesso.");
    }

    private void criarTurma() {
        String codigo = ler("Código da turma: ");
        Professor professor = service.buscarProfessor(ler("Registro do professor: "));
        Curso curso = service.buscarCurso(ler("Código do curso: "));
        service.criarTurma(new Turma(codigo, professor, curso));
        System.out.println("Turma criada com sucesso.");
    }

    private void registrarAvaliacao() {
        String turma = ler("Código da turma: ");
        String matricula = ler("Matrícula do aluno: ");
        String descricao = ler("Descrição da avaliação: ");
        double nota = lerDouble("Nota (0 a 10): ");
        service.registrarAvaliacao(turma, matricula, descricao, nota);
        System.out.println("Avaliação registrada com sucesso.");
    }

    private void testarAutenticacao() {
        String tipo = ler("Tipo (A=aluno, P=professor): ").trim().toUpperCase();
        String identificador = ler(tipo.equals("A") ? "Matrícula do aluno: " : "Registro do professor: ");
        String login = ler("Login: ");
        String senha = ler("Senha: ");
        boolean ok;
        if (tipo.equals("A")) {
            Aluno a = service.buscarAluno(identificador);
            ok = a.autenticar(login, senha);
        } else if (tipo.equals("P")) {
            Professor p = service.buscarProfessor(identificador);
            ok = p.autenticar(login, senha);
        } else throw new IllegalArgumentException("Tipo de usuário inválido.");
        System.out.println(ok ? "Autenticação realizada." : "Login ou senha incorretos.");
    }

    private String ler(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }
    private int lerInt(String mensagem) {
        try { return Integer.parseInt(ler(mensagem)); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Informe um número inteiro válido."); }
    }
    private double lerDouble(String mensagem) {
        try { return Double.parseDouble(ler(mensagem).replace(',', '.')); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Informe uma nota numérica válida."); }
    }
}
