package repository;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {
    private final List<Aluno> alunos = new ArrayList<>();
    public void salvar(Aluno aluno) {
        if (buscarPorMatricula(aluno.getMatricula()) != null) throw new IllegalArgumentException("Matrícula já cadastrada.");
        alunos.add(aluno);
    }
    public Aluno buscarPorMatricula(String matricula) {
        return alunos.stream().filter(a -> a.getMatricula().equalsIgnoreCase(matricula)).findFirst().orElse(null);
    }
    public List<Aluno> listar() { return new ArrayList<>(alunos); }
}
