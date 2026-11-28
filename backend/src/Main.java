import menu.MenuPrincipal;
import repository.DadosMock;

public class Main {

    public static void main(String[] args) {
        DadosMock.inicializar();

        System.out.println("Bem-vindo ao CarbonTrack Space!");
        System.out.println("Sistema de monitoramento ambiental por dados orbitais.");

        MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();
    }
}
