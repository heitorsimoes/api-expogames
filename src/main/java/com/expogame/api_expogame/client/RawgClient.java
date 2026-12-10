package com.expogame.api_expogame.client;

import org.springframework.web.client.RestClient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.expogame.api_expogame.dto.RawgJogoDTO;

@Component 
public class RawgClient {
    //permite realizar requisições HTTP de maneira simples, sem precisar implementar manualmente
    private final RestClient restClient;
    private final String apiKey;

    //restclient.builder - configurar e construir o cliente HTTP
    //value permite recuperar os valores das propriedade configuradas no .yaml
    public RawgClient(
        RestClient restClient,
        @Value("${rawg.api.key}") String apiKey
    ) {
        this.restClient = restClient;
        this.apiKey = apiKey;
    }
    

    public RawgJogoDTO buscarPorSlug(String slug){
        return restClient.get()
        .uri(uriBuilder -> uriBuilder.path("/games/{slug}")
        .queryParam("key", apiKey).build(slug))
        .retrieve()
        .body(RawgJogoDTO.class);
    }

}