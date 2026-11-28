package service;

import java.util.ArrayList;
import java.util.List;

import model.AreaMonitorada;
import model.Organizacao;
import repository.DadosMock;

public class AreaService {

    public void cadastrarArea(AreaMonitorada area) {
        DadosMock.areas.add(area);

        for (Organizacao org : DadosMock.organizacoes) {
            if (org.getId() == area.getIdOrganizacao()) {
                org.adicionarArea(area);
                break;
            }
        }
        System.out.println("Area '" + area.getNome() + "' cadastrada com sucesso!");
    }

    public List<AreaMonitorada> listarAreas(int idOrganizacao) {
        List<AreaMonitorada> resultado = new ArrayList<>();
        for (AreaMonitorada area : DadosMock.areas) {
            if (area.getIdOrganizacao() == idOrganizacao) {
                resultado.add(area);
            }
        }
        return resultado;
    }

    public AreaMonitorada buscarAreaPorId(int id) {
        for (AreaMonitorada area : DadosMock.areas) {
            if (area.getId() == id) {
                return area;
            }
        }
        return null;
    }

    public boolean atualizarStatus(int idArea, String status) {
        AreaMonitorada area = buscarAreaPorId(idArea);
        if (area == null) return false;
        area.atualizarStatus(status);
        return true;
    }

    public boolean removerArea(int idArea) {
        AreaMonitorada area = buscarAreaPorId(idArea);
        if (area == null) return false;

        DadosMock.areas.remove(area);
        for (Organizacao org : DadosMock.organizacoes) {
            if (org.getId() == area.getIdOrganizacao()) {
                org.removerArea(area);
                break;
            }
        }
        System.out.println("Area '" + area.getNome() + "' removida com sucesso!");
        return true;
    }

    public int proximoId() {
        int maior = 0;
        for (AreaMonitorada area : DadosMock.areas) {
            if (area.getId() > maior) maior = area.getId();
        }
        return maior + 1;
    }
}
