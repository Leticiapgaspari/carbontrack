package service;

import java.util.ArrayList;
import java.util.List;

import model.AnaliseAmbiental;
import repository.DadosMock;

public class AnaliseService {

    private static final String[] NIVEIS = {"Baixo", "Médio", "Alto"};
    private static final double[] COBERTURAS = {55.0, 68.0, 74.0, 81.0, 88.0, 92.0};
    private static final double[] CARBONOS = {150.0, 320.0, 580.0, 900.0, 1200.0, 1750.0};
    private static int contadorSimulacao = 0;

    public List<AnaliseAmbiental> listarAnalises() {
        return DadosMock.analises;
    }

    public List<AnaliseAmbiental> buscarPorArea(int idArea) {
        List<AnaliseAmbiental> resultado = new ArrayList<>();
        for (AnaliseAmbiental analise : DadosMock.analises) {
            if (analise.getIdArea() == idArea) {
                resultado.add(analise);
            }
        }
        return resultado;
    }

    public AnaliseAmbiental buscarUltimaPorArea(int idArea) {
        AnaliseAmbiental ultima = null;
        for (AnaliseAmbiental analise : DadosMock.analises) {
            if (analise.getIdArea() == idArea) {
                ultima = analise;
            }
        }
        return ultima;
    }

    public AnaliseAmbiental gerarNovaAnaliseSimulada(int idArea) {
        int novoId = proximoId();

        double cobertura = COBERTURAS[contadorSimulacao % COBERTURAS.length];
        String riscoDesmatamento = NIVEIS[(contadorSimulacao + 1) % NIVEIS.length];
        String riscoQueimada = NIVEIS[(contadorSimulacao + 2) % NIVEIS.length];
        double carbono = CARBONOS[contadorSimulacao % CARBONOS.length];
        contadorSimulacao++;

        AnaliseAmbiental nova = new AnaliseAmbiental(novoId, idArea, "01/06/2026",
                cobertura, riscoDesmatamento, riscoQueimada, carbono, 0, "Sentinel-2 (Simulado)");
        nova.setIndiceVerde(nova.calcularIndiceVerde());

        DadosMock.analises.add(nova);
        return nova;
    }

    public int proximoId() {
        int maior = 0;
        for (AnaliseAmbiental analise : DadosMock.analises) {
            if (analise.getId() > maior) maior = analise.getId();
        }
        return maior + 1;
    }
}
