package model;

public class AnaliseAmbiental extends Exibivel {

    private int id;
    private int idArea;
    private String dataAnalise;
    private double coberturaVegetal;
    private String riscoDesmatamento;
    private String riscoQueimada;
    private double carbonoPreservado;
    private int indiceVerde;
    private String fonteSimulada;

    public AnaliseAmbiental() {
    }

    public AnaliseAmbiental(int id, int idArea, String dataAnalise,
                            double coberturaVegetal, String riscoDesmatamento,
                            String riscoQueimada, double carbonoPreservado,
                            int indiceVerde, String fonteSimulada) {
        this.id = id;
        this.idArea = idArea;
        this.dataAnalise = dataAnalise;
        this.coberturaVegetal = coberturaVegetal;
        this.riscoDesmatamento = riscoDesmatamento;
        this.riscoQueimada = riscoQueimada;
        this.carbonoPreservado = carbonoPreservado;
        this.indiceVerde = indiceVerde;
        this.fonteSimulada = fonteSimulada;
    }

    public int calcularIndiceVerde() {
        double indice = coberturaVegetal;
        indice -= penalidadeRisco(riscoDesmatamento);
        indice -= penalidadeRisco(riscoQueimada);
        if (indice < 0) indice = 0;
        if (indice > 100) indice = 100;
        return (int)(indice + 0.5);
    }

    private int penalidadeRisco(String risco) {
        if (risco == null) return 0;
        switch (risco) {
            case "Alto":   return 8;
            case "Medio":
            case "Médio":  return 4;
            default:       return 0;
        }
    }

    public String classificarRisco() {
        int nivelDesmatamento = nivelRisco(riscoDesmatamento);
        int nivelQueimada = nivelRisco(riscoQueimada);
        int maior;
        if (nivelDesmatamento >= nivelQueimada) {
            maior = nivelDesmatamento;
        } else {
            maior = nivelQueimada;
        }
        switch (maior) {
            case 3:  return "Alto";
            case 2:  return "Medio";
            default: return "Baixo";
        }
    }

    private int nivelRisco(String risco) {
        if (risco == null) return 1;
        switch (risco) {
            case "Alto":   return 3;
            case "Medio":
            case "Médio":  return 2;
            default:       return 1;
        }
    }

    @Override
    public void exibir() {
        System.out.println("\n===== ANALISE AMBIENTAL =====");
        System.out.println("Data analise........: " + dataAnalise);
        System.out.println("Cobertura vegetal...: " + coberturaVegetal + "%");
        System.out.println("Risco desmatamento..: " + riscoDesmatamento);
        System.out.println("Risco queimada......: " + riscoQueimada);
        System.out.println("Carbono preservado..: " + carbonoPreservado + " tCO2");
        System.out.println("Indice verde........: " + indiceVerde);
        System.out.println("Fonte simulada......: " + fonteSimulada);
        System.out.println("Classificacao risco.: " + classificarRisco());
        System.out.println("=============================");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdArea() { return idArea; }
    public void setIdArea(int idArea) { this.idArea = idArea; }

    public String getDataAnalise() { return dataAnalise; }
    public void setDataAnalise(String dataAnalise) { this.dataAnalise = dataAnalise; }

    public double getCoberturaVegetal() { return coberturaVegetal; }
    public void setCoberturaVegetal(double coberturaVegetal) { this.coberturaVegetal = coberturaVegetal; }

    public String getRiscoDesmatamento() { return riscoDesmatamento; }
    public void setRiscoDesmatamento(String riscoDesmatamento) { this.riscoDesmatamento = riscoDesmatamento; }

    public String getRiscoQueimada() { return riscoQueimada; }
    public void setRiscoQueimada(String riscoQueimada) { this.riscoQueimada = riscoQueimada; }

    public double getCarbonoPreservado() { return carbonoPreservado; }
    public void setCarbonoPreservado(double carbonoPreservado) { this.carbonoPreservado = carbonoPreservado; }

    public int getIndiceVerde() { return indiceVerde; }
    public void setIndiceVerde(int indiceVerde) { this.indiceVerde = indiceVerde; }

    public String getFonteSimulada() { return fonteSimulada; }
    public void setFonteSimulada(String fonteSimulada) { this.fonteSimulada = fonteSimulada; }

    @Override
    public String toString() {
        return "[" + id + "] Area " + idArea + " - " + dataAnalise
                + " | Cobertura: " + coberturaVegetal + "% | Indice verde: " + indiceVerde;
    }
}
