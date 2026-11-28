package service;

import java.util.List;

import model.Organizacao;
import repository.DadosMock;

public class OrganizacaoService {

    public Organizacao login(String email, String senha) {
        for (Organizacao org : DadosMock.organizacoes) {
            if (org.autenticar(email, senha)) {
                return org;
            }
        }
        return null;
    }

    public Organizacao buscarPorId(int id) {
        for (Organizacao org : DadosMock.organizacoes) {
            if (org.getId() == id) {
                return org;
            }
        }
        return null;
    }

    public List<Organizacao> listarOrganizacoes() {
        return DadosMock.organizacoes;
    }
}
