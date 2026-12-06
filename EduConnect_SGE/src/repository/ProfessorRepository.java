package repository;

import model.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {
    private final List<Professor> professores = new ArrayList<>();
    public void salvar(Professor professor) {
        if (buscarPorRegistro(professor.getRegistro()) != null) throw new IllegalArgumentException("Registro já cadastrado.");
        professores.add(professor);
    }
    public Professor buscarPorRegistro(String registro) {
        return professores.stream().filter(p -> p.getRegistro().equalsIgnoreCase(registro)).findFirst().orElse(null);
    }
    public List<Professor> listar() { return new ArrayList<>(professores); }
}
