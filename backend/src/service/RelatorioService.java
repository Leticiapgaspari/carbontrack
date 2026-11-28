package service;

import java.util.List;

import model.RelatorioAmbiental;
import repository.DadosMock;

public class RelatorioService {

    public List<RelatorioAmbiental> listarRelatorios() {
        return DadosMock.relatorios;
    }

    public RelatorioAmbiental buscarPorArea(int idArea) {
        for (RelatorioAmbiental relatorio : DadosMock.relatorios) {
            if (relatorio.getIdArea() == idArea) {
                return relatorio;
            }
        }
        return null;
    }
}
