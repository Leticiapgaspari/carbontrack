package model;

import java.util.ArrayList;
import java.util.List;

public class Organizacao extends Exibivel {

    private int id;
    private String nome;
    private String tipo;
    private String cnpj;
    private String email;
    private String senha;
    private String statusConta;
    private List<AreaMonitorada> areas;

    public Organizacao() {
        this.areas = new ArrayList<>();
    }

    public Organizacao(int id, String nome, String tipo, String cnpj,
                       String email, String senha, String statusConta) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.cnpj = cnpj;
        this.email = email;
        this.senha = senha;
        this.statusConta = statusConta;
        this.areas = new ArrayList<>();
    }

    public boolean autenticar(String email, String senha) {
        return this.email.equalsIgnoreCase(email) && this.senha.equals(senha);
    }

    public void adicionarArea(AreaMonitorada area) {
        this.areas.add(area);
    }

    public void removerArea(AreaMonitorada area) {
        this.areas.remove(area);
    }

    public void listarAreas() {
        System.out.println("\n=== AREAS DA ORGANIZACAO: " + nome + " ===");
        if (areas.isEmpty()) {
            System.out.println("Nenhuma area monitorada cadastrada.");
            return;
        }
        for (AreaMonitorada area : areas) {
            area.exibirResumo();
        }
    }

    @Override
    public void exibir() {
        System.out.println("\n========= MEU PERFIL =========");
        System.out.println("ID............: " + id);
        System.out.println("Nome..........: " + nome);
        System.out.println("Tipo..........: " + tipo);
        System.out.println("CNPJ..........: " + cnpj);
        System.out.println("E-mail........: " + email);
        System.out.println("Status conta..: " + statusConta);
        System.out.println("Total de areas: " + areas.size());
        System.out.println("==============================");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getStatusConta() { return statusConta; }
    public void setStatusConta(String statusConta) { this.statusConta = statusConta; }

    public List<AreaMonitorada> getAreas() { return areas; }
    public void setAreas(List<AreaMonitorada> areas) { this.areas = areas; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (" + tipo + ") - " + statusConta;
    }
}
