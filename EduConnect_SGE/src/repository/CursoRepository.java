package repository;

import model.Curso;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {
    private final List<Curso> cursos = new ArrayList<>();
    public void salvar(Curso curso) {
        if (buscarPorCodigo(curso.getCodigo()) != null) throw new IllegalArgumentException("Código de curso já cadastrado.");
        cursos.add(curso);
    }
    public Curso buscarPorCodigo(String codigo) {
        return cursos.stream().filter(c -> c.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElse(null);
    }
    public List<Curso> listar() { return new ArrayList<>(cursos); }
}
