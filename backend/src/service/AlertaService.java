package service;

import java.util.ArrayList;
import java.util.List;

import model.AlertaAmbiental;
import repository.DadosMock;

public class AlertaService {

    public List<AlertaAmbiental> listarAlertas() {
        return DadosMock.alertas;
    }

    public List<AlertaAmbiental> buscarPorArea(int idArea) {
        List<AlertaAmbiental> resultado = new ArrayList<>();
        for (AlertaAmbiental alerta : DadosMock.alertas) {
            if (alerta.getIdArea() == idArea) {
                resultado.add(alerta);
            }
        }
        return resultado;
    }

    public AlertaAmbiental buscarPorId(int idAlerta) {
        for (AlertaAmbiental alerta : DadosMock.alertas) {
            if (alerta.getId() == idAlerta) {
                return alerta;
            }
        }
        return null;
    }

    public boolean ativarAlerta(int idAlerta) {
        AlertaAmbiental alerta = buscarPorId(idAlerta);
        if (alerta == null) return false;
        alerta.ativarAlerta();
        return true;
    }

    public boolean resolverAlerta(int idAlerta) {
        AlertaAmbiental alerta = buscarPorId(idAlerta);
        if (alerta == null) return false;
        alerta.resolverAlerta();
        return true;
    }
}
