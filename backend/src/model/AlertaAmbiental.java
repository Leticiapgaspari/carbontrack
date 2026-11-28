package model;

public class AlertaAmbiental extends Exibivel {

    private int id;
    private int idAnalise;
    private int idArea;
    private String tipo;
    private String severidade;
    private String descricao;
    private String dataAlerta;
    private String status;

    public AlertaAmbiental() {
    }

    public AlertaAmbiental(int id, int idAnalise, int idArea, String tipo,
                           String severidade, String descricao,
                           String dataAlerta, String status) {
        this.id = id;
        this.idAnalise = idAnalise;
        this.idArea = idArea;
        this.tipo = tipo;
        this.severidade = severidade;
        this.descricao = descricao;
        this.dataAlerta = dataAlerta;
        this.status = status;
    }

    public void ativarAlerta() {
        this.status = "Ativo";
        System.out.println("Alerta [" + id + "] ativado.");
    }

    public void resolverAlerta() {
        this.status = "Resolvido";
        System.out.println("Alerta [" + id + "] resolvido.");
    }

    @Override
    public void exibir() {
        System.out.println("\n----- ALERTA AMBIENTAL -----");
        System.out.println("Tipo......: " + tipo);
        System.out.println("Severidade: " + severidade);
        System.out.println("Status....: " + status);
        System.out.println("Descricao.: " + descricao);
        System.out.println("----------------------------");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdAnalise() { return idAnalise; }
    public void setIdAnalise(int idAnalise) { this.idAnalise = idAnalise; }

    public int getIdArea() { return idArea; }
    public void setIdArea(int idArea) { this.idArea = idArea; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getSeveridade() { return severidade; }
    public void setSeveridade(String severidade) { this.severidade = severidade; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDataAlerta() { return dataAlerta; }
    public void setDataAlerta(String dataAlerta) { this.dataAlerta = dataAlerta; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "[" + id + "] " + tipo + " (" + severidade + ") - " + status;
    }
}
