package repository;

import model.Turma;
import java.util.ArrayList;
import java.util.List;

public class TurmaRepository {
    private final List<Turma> turmas = new ArrayList<>();
    public void salvar(Turma turma) {
        if (buscarPorCodigo(turma.getCodigo()) != null) throw new IllegalArgumentException("Código de turma já cadastrado.");
        turmas.add(turma);
    }
    public Turma buscarPorCodigo(String codigo) {
        return turmas.stream().filter(t -> t.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElse(null);
    }
    public List<Turma> listar() { return new ArrayList<>(turmas); }
}
