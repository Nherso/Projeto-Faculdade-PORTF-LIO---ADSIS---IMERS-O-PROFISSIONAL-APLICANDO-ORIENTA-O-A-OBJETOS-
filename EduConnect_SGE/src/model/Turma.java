package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos = new ArrayList<>();
    private Map<Aluno, List<Avaliacao>> avaliacoes = new LinkedHashMap<>();

    public Turma(String codigo, Professor professor, Curso curso) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código da turma obrigatório.");
        if (professor == null || curso == null) throw new IllegalArgumentException("Professor e curso são obrigatórios.");
        this.codigo = codigo.trim();
        this.professor = professor;
        this.curso = curso;
    }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public Curso getCurso() { return curso; }
    public List<Aluno> getListaAlunos() { return new ArrayList<>(listaAlunos); }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) throw new IllegalArgumentException("Aluno inválido.");
        if (listaAlunos.contains(aluno)) throw new IllegalArgumentException("Aluno já está matriculado nesta turma.");
        listaAlunos.add(aluno);
        avaliacoes.put(aluno, new ArrayList<>());
    }

    public void removerAluno(String matricula) {
        Aluno encontrado = listaAlunos.stream()
            .filter(a -> a.getMatricula().equalsIgnoreCase(matricula)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado nesta turma."));
        listaAlunos.remove(encontrado);
        avaliacoes.remove(encontrado);
    }

    public void adicionarAvaliacao(String matricula, Avaliacao avaliacao) {
        Aluno aluno = listaAlunos.stream()
            .filter(a -> a.getMatricula().equalsIgnoreCase(matricula)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Aluno não está matriculado nesta turma."));
        avaliacoes.get(aluno).add(avaliacao);
    }

    public Map<Aluno, List<Avaliacao>> getAvaliacoes() { return avaliacoes; }

    public String resumo() {
        return "Turma: " + codigo + "\nProfessor: " + professor.getNome()
            + "\nCurso: " + curso.getNome() + "\nAlunos matriculados: " + listaAlunos.size();
    }
}
