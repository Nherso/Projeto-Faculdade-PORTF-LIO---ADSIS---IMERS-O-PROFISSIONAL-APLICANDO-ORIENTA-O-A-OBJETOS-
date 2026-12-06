package service;

import model.*;
import repository.*;
import java.util.ArrayList;
import java.util.List;

public class GestaoService {
    private final AlunoRepository alunos = new AlunoRepository();
    private final ProfessorRepository professores = new ProfessorRepository();
    private final CursoRepository cursos = new CursoRepository();
    private final TurmaRepository turmas = new TurmaRepository();

    public void cadastrarAluno(Aluno a) { alunos.salvar(a); }
    public void cadastrarProfessor(Professor p) { professores.salvar(p); }
    public void cadastrarCurso(Curso c) { cursos.salvar(c); }
    public void criarTurma(Turma t) { turmas.salvar(t); }

    public Aluno buscarAluno(String matricula) {
        Aluno a = alunos.buscarPorMatricula(matricula);
        if (a == null) throw new IllegalArgumentException("Aluno não encontrado.");
        return a;
    }
    public Professor buscarProfessor(String registro) {
        Professor p = professores.buscarPorRegistro(registro);
        if (p == null) throw new IllegalArgumentException("Professor não encontrado.");
        return p;
    }
    public Curso buscarCurso(String codigo) {
        Curso c = cursos.buscarPorCodigo(codigo);
        if (c == null) throw new IllegalArgumentException("Curso não encontrado.");
        return c;
    }
    public Turma buscarTurma(String codigo) {
        Turma t = turmas.buscarPorCodigo(codigo);
        if (t == null) throw new IllegalArgumentException("Turma não encontrada.");
        return t;
    }
    public void matricularAluno(String codigoTurma, String matricula) {
        buscarTurma(codigoTurma).adicionarAluno(buscarAluno(matricula));
    }
    public void removerAluno(String codigoTurma, String matricula) {
        buscarTurma(codigoTurma).removerAluno(matricula);
    }
    public void registrarAvaliacao(String codigoTurma, String matricula, String descricao, double nota) {
        Avaliacao a = new Avaliacao(descricao);
        a.atribuirNota(nota);
        buscarTurma(codigoTurma).adicionarAvaliacao(matricula, a);
    }

    public List<String> relatoriosGerais() {
        List<String> relatorios = new ArrayList<>();
        for (Aluno a : alunos.listar()) relatorios.add(a.gerarRelatorio());
        for (Professor p : professores.listar()) relatorios.add(p.gerarRelatorio());
        for (Curso c : cursos.listar()) relatorios.add(c.gerarRelatorio());
        for (Turma t : turmas.listar()) relatorios.add(t.resumo());
        return relatorios;
    }

    public List<Aluno> listarAlunos() { return alunos.listar(); }
    public List<Professor> listarProfessores() { return professores.listar(); }
    public List<Curso> listarCursos() { return cursos.listar(); }
    public List<Turma> listarTurmas() { return turmas.listar(); }
}
