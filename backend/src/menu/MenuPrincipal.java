package menu;

import java.util.List;
import java.util.Scanner;
import model.AlertaAmbiental;
import model.AnaliseAmbiental;
import model.AreaMonitorada;
import model.Exibivel;
import model.Organizacao;
import model.RelatorioAmbiental;
import service.AlertaService;
import service.AnaliseService;
import service.AreaService;
import service.OrganizacaoService;
import service.RelatorioService;

public class MenuPrincipal {

    private final Scanner scanner = new Scanner(System.in);

    private final OrganizacaoService organizacaoService = new OrganizacaoService();
    private final AreaService areaService = new AreaService();
    private final AnaliseService analiseService = new AnaliseService();
    private final AlertaService alertaService = new AlertaService();
    private final RelatorioService relatorioService = new RelatorioService();

    private Organizacao organizacaoLogada;

    public void iniciar() {
        int opcao;
        do {
            exibirMenuInicial();
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    fazerLogin();
                    break;
                case 2:
                    listarOrganizacoes();
                    break;
                case 0:
                    System.out.println("\nEncerrando o CarbonTrack Space. Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void exibirMenuInicial() {
        System.out.println("\n=========================");
        System.out.println("    CARBONTRACK SPACE");
        System.out.println("=========================");
        System.out.println("1 - Login");
        System.out.println("2 - Listar Organizacoes");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    private void fazerLogin() {
        System.out.println("\n===== LOGIN =====");
        System.out.print("E-mail: ");
        String email = scanner.nextLine().trim();
        System.out.print("Senha.: ");
        String senha = scanner.nextLine().trim();

        Organizacao org = organizacaoService.login(email, senha);
        if (org == null) {
            System.out.println("Credenciais invalidas. Verifique e-mail e senha.");
            return;
        }
        organizacaoLogada = org;
        System.out.println("\nBem-vindo(a), " + org.getNome() + "!");
        exibirMenuLogado();
    }

    private void listarOrganizacoes() {
        System.out.println("\n===== ORGANIZACOES CADASTRADAS =====");
        List<Organizacao> orgs = organizacaoService.listarOrganizacoes();
        for (Organizacao org : orgs) {
            System.out.println(org);
        }
    }

    private void exibirMenuLogado() {
        int opcao;
        do {
            System.out.println("\n===== MENU (" + organizacaoLogada.getNome() + ") =====");
            System.out.println("1 - Meu Perfil");
            System.out.println("2 - Minhas Areas");
            System.out.println("3 - Detalhes de uma Area");
            System.out.println("4 - Cadastrar Nova Area");
            System.out.println("5 - Atualizar Status da Area");
            System.out.println("6 - Ver Analises Ambientais");
            System.out.println("7 - Ver Alertas Ambientais");
            System.out.println("8 - Ver Relatorios Ambientais");
            System.out.println("9 - Solicitar Nova Analise Orbital");
            System.out.println("0 - Logout");
            System.out.print("Escolha uma opcao: ");

            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    exibir(organizacaoLogada);
                    break;
                case 2:
                    minhasAreas();
                    break;
                case 3:
                    detalhesDeUmaArea();
                    break;
                case 4:
                    cadastrarNovaArea();
                    break;
                case 5:
                    atualizarStatusArea();
                    break;
                case 6:
                    verAnalises();
                    break;
                case 7:
                    verAlertas();
                    break;
                case 8:
                    verRelatorios();
                    break;
                case 9:
                    solicitarNovaAnalise();
                    break;
                case 0:
                    System.out.println("Logout realizado com sucesso.");
                    organizacaoLogada = null;
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void minhasAreas() {
        List<AreaMonitorada> areas = areaService.listarAreas(organizacaoLogada.getId());
        System.out.println("\n===== MINHAS AREAS =====");
        if (areas.isEmpty()) {
            System.out.println("Nenhuma area cadastrada.");
            return;
        }
        for (AreaMonitorada area : areas) {
            area.exibirResumo();
        }
    }

    private void detalhesDeUmaArea() {
        AreaMonitorada area = selecionarArea();
        if (area != null) {
            exibir(area);
        }
    }

    private void cadastrarNovaArea() {
        System.out.println("\n===== CADASTRAR NOVA AREA =====");
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Estado (UF): ");
        String estado = scanner.nextLine().trim();
        System.out.print("Bioma: ");
        String bioma = scanner.nextLine().trim();
        System.out.print("Tamanho (hectares): ");
        double hectares = lerDouble();
        System.out.print("Objetivo do monitoramento: ");
        String objetivo = scanner.nextLine().trim();
        System.out.print("Status (ex.: Estavel, Atencao, Critico, Monitorando): ");
        String status = scanner.nextLine().trim();

        AreaMonitorada nova = new AreaMonitorada(areaService.proximoId(),
                organizacaoLogada.getId(), nome, estado, bioma, hectares, objetivo, status);
        areaService.cadastrarArea(nova);
    }

    private void atualizarStatusArea() {
        AreaMonitorada area = selecionarArea();
        if (area == null) {
            return;
        }
        System.out.print("Novo status: ");
        String status = scanner.nextLine().trim();
        areaService.atualizarStatus(area.getId(), status);
    }

    private void verAnalises() {
        AreaMonitorada area = selecionarArea();
        if (area == null) {
            return;
        }
        List<AnaliseAmbiental> analises = analiseService.buscarPorArea(area.getId());
        if (analises.isEmpty()) {
            System.out.println("Nenhuma analise encontrada para esta area.");
            return;
        }
        for (AnaliseAmbiental analise : analises) {
            exibir(analise);
        }
    }

    private void verAlertas() {
        AreaMonitorada area = selecionarArea();
        if (area == null) {
            return;
        }
        List<AlertaAmbiental> alertas = alertaService.buscarPorArea(area.getId());
        if (alertas.isEmpty()) {
            System.out.println("Nenhum alerta encontrado para esta area.");
            return;
        }
        for (AlertaAmbiental alerta : alertas) {
            exibir(alerta);
        }
    }

    private void verRelatorios() {
        AreaMonitorada area = selecionarArea();
        if (area == null) {
            return;
        }
        RelatorioAmbiental relatorio = relatorioService.buscarPorArea(area.getId());
        if (relatorio == null) {
            System.out.println("Nenhum relatorio encontrado para esta area.");
            return;
        }
        exibir(relatorio);
    }

    private void solicitarNovaAnalise() {
        AreaMonitorada area = selecionarArea();
        if (area == null) {
            return;
        }
        System.out.println("\nSolicitando nova analise orbital simulada para a area: "
                + area.getNome() + "...");
        AnaliseAmbiental nova = analiseService.gerarNovaAnaliseSimulada(area.getId());
        System.out.println("Nova analise gerada com sucesso!");
        exibir(nova);
    }

    private AreaMonitorada selecionarArea() {
        List<AreaMonitorada> areas = areaService.listarAreas(organizacaoLogada.getId());
        if (areas.isEmpty()) {
            System.out.println("Voce ainda nao possui areas cadastradas.");
            return null;
        }
        System.out.println("\n===== SELECIONE UMA AREA =====");
        for (AreaMonitorada area : areas) {
            area.exibirResumo();
        }
        System.out.print("Digite o ID da area: ");
        int idArea = lerOpcao();

        AreaMonitorada area = areaService.buscarAreaPorId(idArea);
        if (area == null || area.getIdOrganizacao() != organizacaoLogada.getId()) {
            System.out.println("Area invalida ou nao pertence a sua organizacao.");
            return null;
        }
        return area;
    }

    private void exibir(Exibivel entidade) {
        entidade.exibir();
    }

    private int lerOpcao() {
        String entrada = scanner.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double lerDouble() {
        String entrada = scanner.nextLine().trim().replace(",", ".");
        try {
            return Double.parseDouble(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido, assumindo 0.");
            return 0;
        }
    }
}
