import model.Administrador;
import service.GestaoService;
import ui.Menu;

public class Main {
    public static void main(String[] args) {
        GestaoService service = new GestaoService();

        // Usuário administrador de demonstração da Fase 5.
        Administrador admin = new Administrador("Administrador EduConnect", "TI", "admin", "1234");
        System.out.println("EduConnect SGE iniciado.");
        System.out.println("Administrador de demonstração criado: " + admin.getLogin()
            + " | autenticação: " + (admin.autenticar("admin", "1234") ? "válida" : "inválida"));

        new Menu(service).iniciar();
    }
}
