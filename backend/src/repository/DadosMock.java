package repository;

import java.util.ArrayList;
import java.util.List;

import model.AlertaAmbiental;
import model.AnaliseAmbiental;
import model.AreaMonitorada;
import model.Organizacao;
import model.RelatorioAmbiental;

public class DadosMock {

    public static List<Organizacao> organizacoes = new ArrayList<>();
    public static List<AreaMonitorada> areas = new ArrayList<>();
    public static List<AnaliseAmbiental> analises = new ArrayList<>();
    public static List<AlertaAmbiental> alertas = new ArrayList<>();
    public static List<RelatorioAmbiental> relatorios = new ArrayList<>();

    private static boolean inicializado = false;

    public static void inicializar() {
        if (inicializado) return;

        popularOrganizacoes();
        popularAreas();
        popularAnalises();
        popularAlertas();
        popularRelatorios();
        vincularAreasAsOrganizacoes();

        inicializado = true;
    }

    private static void popularOrganizacoes() {
        organizacoes.add(new Organizacao(1, "Fazenda Vale Verde", "Fazenda",
                "12.345.678/0001-90", "fazenda@carbontrack.com", "F123456", "Ativa"));
        organizacoes.add(new Organizacao(2, "Instituto Verde Vivo", "ONG Ambiental",
                "23.456.789/0001-80", "ong@carbontrack.com", "O123456", "Ativa"));
        organizacoes.add(new Organizacao(3, "Secretaria Ambiental da Amazonia", "Governo",
                "34.567.890/0001-70", "governo@carbontrack.com", "S123456", "Ativa"));
    }

    private static void popularAreas() {
        areas.add(new AreaMonitorada(1, 1, "Reserva Legal Norte", "GO", "Cerrado", 320,
                "Monitorar reserva legal, cobertura vegetal e risco de queimada na propriedade.",
                "Atenção"));
        areas.add(new AreaMonitorada(2, 2, "Mata Atlântica Protegida", "BA", "Mata Atlântica", 850,
                "Acompanhar preservação ambiental e identificar possíveis sinais de degradação.",
                "Estável"));
        areas.add(new AreaMonitorada(3, 2, "Corredor Verde Sul", "PR", "Mata Atlântica", 430,
                "Monitorar recuperação ambiental e conectividade entre áreas verdes.",
                "Monitorando"));
        areas.add(new AreaMonitorada(4, 3, "Trecho Amazônia A-17", "AM", "Amazônia", 2500,
                "Fiscalizar possível perda de cobertura vegetal em área crítica.",
                "Crítico"));
        areas.add(new AreaMonitorada(5, 3, "Reserva Rio Norte", "PA", "Amazônia", 1800,
                "Acompanhar risco de queimada e pressão de desmatamento.",
                "Atenção"));
        areas.add(new AreaMonitorada(6, 3, "Zona de Fiscalização Leste", "MT", "Amazônia", 3200,
                "Monitoramento preventivo de grande extensão territorial.",
                "Monitorando"));
    }

    private static void popularAnalises() {
        analises.add(new AnaliseAmbiental(1, 1, "01/06/2026", 74, "Médio", "Alto", 180, 74, "Sentinel-2"));
        analises.add(new AnaliseAmbiental(2, 2, "01/06/2026", 91, "Baixo", "Baixo", 620, 91, "Sentinel-2"));
        analises.add(new AnaliseAmbiental(3, 3, "01/06/2026", 78, "Médio", "Baixo", 310, 78, "Sentinel-2"));
        analises.add(new AnaliseAmbiental(4, 4, "01/06/2026", 63, "Alto", "Médio", 1400, 58, "Sentinel-2"));
        analises.add(new AnaliseAmbiental(5, 5, "01/06/2026", 71, "Médio", "Alto", 1050, 69, "Sentinel-2"));
        analises.add(new AnaliseAmbiental(6, 6, "01/06/2026", 84, "Baixo", "Médio", 1900, 82, "Sentinel-2"));
    }

    private static void popularAlertas() {
        alertas.add(new AlertaAmbiental(1, 1, 1, "Risco de queimada", "Alta",
                "Foi identificado risco elevado de queimada na área monitorada, exigindo acompanhamento preventivo.",
                "01/06/2026", "Ativo"));
        alertas.add(new AlertaAmbiental(2, 3, 3, "Redução de cobertura vegetal", "Média",
                "A análise identificou redução moderada na cobertura vegetal da área, recomendando novo acompanhamento.",
                "01/06/2026", "Em análise"));
        alertas.add(new AlertaAmbiental(3, 4, 4, "Possível desmatamento", "Crítica",
                "A análise indicou risco alto de desmatamento em trecho monitorado da Amazônia.",
                "01/06/2026", "Ativo"));
        alertas.add(new AlertaAmbiental(4, 4, 4, "Perda de cobertura vegetal", "Alta",
                "Foi identificada redução significativa na cobertura vegetal da área monitorada.",
                "01/06/2026", "Ativo"));
        alertas.add(new AlertaAmbiental(5, 5, 5, "Risco de queimada", "Alta",
                "A região apresenta risco elevado de queimada, exigindo prioridade de monitoramento.",
                "01/06/2026", "Ativo"));
        alertas.add(new AlertaAmbiental(6, 6, 6, "Monitoramento preventivo", "Média",
                "A área apresenta risco moderado e deve continuar em acompanhamento preventivo.",
                "01/06/2026", "Em análise"));
    }

    private static void popularRelatorios() {
        relatorios.add(new RelatorioAmbiental(1, 1, "01/06/2026",
                "A Reserva Legal Norte apresenta cobertura vegetal moderada, mas possui risco elevado de queimada.",
                "Recomenda-se monitoramento contínuo, reforço na prevenção contra queimadas e nova análise orbital nos próximos dias."));
        relatorios.add(new RelatorioAmbiental(2, 2, "01/06/2026",
                "A Mata Atlântica Protegida apresenta alta cobertura vegetal e baixo risco ambiental no momento.",
                "Manter o acompanhamento periódico e utilizar os dados como evidência de preservação ambiental."));
        relatorios.add(new RelatorioAmbiental(3, 3, "01/06/2026",
                "O Corredor Verde Sul apresenta boa cobertura vegetal, porém há sinais moderados de redução na vegetação.",
                "Realizar nova análise ambiental e acompanhar a recuperação da área nos próximos ciclos de monitoramento."));
        relatorios.add(new RelatorioAmbiental(4, 4, "01/06/2026",
                "O Trecho Amazônia A-17 apresenta situação crítica, com risco alto de desmatamento e redução significativa da cobertura vegetal.",
                "Priorizar fiscalização ambiental, solicitar nova análise orbital e acompanhar alertas ativos da região."));
        relatorios.add(new RelatorioAmbiental(5, 5, "01/06/2026",
                "A Reserva Rio Norte apresenta estado de atenção, com risco elevado de queimada e pressão moderada de desmatamento.",
                "Reforçar o monitoramento preventivo e acompanhar focos de calor na região."));
        relatorios.add(new RelatorioAmbiental(6, 6, "01/06/2026",
                "A Zona de Fiscalização Leste apresenta boa cobertura vegetal, mas ainda exige acompanhamento preventivo.",
                "Manter o monitoramento regular e comparar os próximos dados orbitais para identificar possíveis alterações."));
    }

    private static void vincularAreasAsOrganizacoes() {
        for (AreaMonitorada area : areas) {
            for (Organizacao org : organizacoes) {
                if (org.getId() == area.getIdOrganizacao()) {
                    org.adicionarArea(area);
                    break;
                }
            }
        }
    }

    private DadosMock() {
    }
}
