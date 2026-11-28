package model;

public class RelatorioAmbiental extends Exibivel {

    private int id;
    private int idArea;
    private String dataGeracao;
    private String resumo;
    private String recomendacao;

    public RelatorioAmbiental() {
    }

    public RelatorioAmbiental(int id, int idArea, String dataGeracao,
                              String resumo, String recomendacao) {
        this.id = id;
        this.idArea = idArea;
        this.dataGeracao = dataGeracao;
        this.resumo = resumo;
        this.recomendacao = recomendacao;
    }

    public String gerarResumo() {
        return resumo;
    }

    @Override
    public void exibir() {
        System.out.println("\n===== RELATORIO AMBIENTAL =====");
        System.out.println("Data geracao: " + dataGeracao);
        System.out.println("Resumo......: " + resumo);
        System.out.println("Recomendacao: " + recomendacao);
        System.out.println("===============================");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdArea() { return idArea; }
    public void setIdArea(int idArea) { this.idArea = idArea; }

    public String getDataGeracao() { return dataGeracao; }
    public void setDataGeracao(String dataGeracao) { this.dataGeracao = dataGeracao; }

    public String getResumo() { return resumo; }
    public void setResumo(String resumo) { this.resumo = resumo; }

    public String getRecomendacao() { return recomendacao; }
    public void setRecomendacao(String recomendacao) { this.recomendacao = recomendacao; }

    @Override
    public String toString() {
        return "[" + id + "] Relatorio da area " + idArea + " - " + dataGeracao;
    }
}
