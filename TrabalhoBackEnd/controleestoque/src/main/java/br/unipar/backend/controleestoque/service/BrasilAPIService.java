package br.unipar.backend.controleestoque.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BrasilAPIService {

    private final RestTemplate restTemplate;

    public BrasilAPIService() {
        this.restTemplate = new RestTemplate();
    }

    // Exemplo de um método que buscaria dados de CEP
    public String buscarDadosExternos(String path) {
        String url = "https://brasilapi.com.br/api/" + path;
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e) {
            return "Erro ao buscar dados na BrasilAPI: " + e.getMessage();
        }
    }
}