package model;

public class AreaMonitorada extends Exibivel {

    private int id;
    private int idOrganizacao;
    private String nome;
    private String estado;
    private String bioma;
    private double tamanhoHectares;
    private String objetivoMonitoramento;
    private String status;
    private String imagem;

    public AreaMonitorada() {
    }

    public AreaMonitorada(int id, int idOrganizacao, String nome, String estado,
                          String bioma, double tamanhoHectares,
                          String objetivoMonitoramento, String status) {
        this.id = id;
        this.idOrganizacao = idOrganizacao;
        this.nome = nome;
        this.estado = estado;
        this.bioma = bioma;
        this.tamanhoHectares = tamanhoHectares;
        this.objetivoMonitoramento = objetivoMonitoramento;
        this.status = status;
    }

    public void atualizarStatus(String status) {
        this.status = status;
        System.out.println("Status da area '" + nome + "' atualizado para: " + status);
    }

    public void exibirResumo() {
        System.out.println("[" + id + "] " + nome + " - " + estado
                + " | " + bioma + " | " + tamanhoHectares + " ha | Status: " + status);
    }

    @Override
    public void exibir() {
        System.out.println("\n===== DETALHES DA AREA =====");
        System.out.println("Nome.....: " + nome);
        System.out.println("Estado...: " + estado);
        System.out.println("Bioma....: " + bioma);
        System.out.println("Hectares.: " + tamanhoHectares);
        System.out.println("Status...: " + status);
        System.out.println("Objetivo.: " + objetivoMonitoramento);
        System.out.println("============================");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdOrganizacao() { return idOrganizacao; }
    public void setIdOrganizacao(int idOrganizacao) { this.idOrganizacao = idOrganizacao; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getBioma() { return bioma; }
    public void setBioma(String bioma) { this.bioma = bioma; }

    public double getTamanhoHectares() { return tamanhoHectares; }
    public void setTamanhoHectares(double tamanhoHectares) { this.tamanhoHectares = tamanhoHectares; }

    public String getObjetivoMonitoramento() { return objetivoMonitoramento; }
    public void setObjetivoMonitoramento(String obj) { this.objetivoMonitoramento = obj; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - " + estado + " (" + bioma + ") - " + status;
    }
}
