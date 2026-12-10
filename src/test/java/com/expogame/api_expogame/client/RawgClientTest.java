
package com.expogame.api_expogame.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.expogame.api_expogame.dto.RawgJogoDTO;

@SpringBootTest
public class RawgClientTest {

    @Autowired
    private RawgClient rawgClient;

    /*@Test
    public void deveBuscarDetalhesDeUmJogo() {

        String slug = "god-of-war";

        RawgJogoDTO jogo = rawgClient.buscarPorSlug(slug);

        assertNotNull(jogo, "O objeto retornado é nulo");
        assertEquals(slug, jogo.getSlug());
        assertNotNull(jogo.getNome());
    }*/
   @Test
    public void deveBuscarDetalhesDeUmJogo() {
        String slug = "god-of-war";

        RawgJogoDTO jogo = rawgClient.buscarPorSlug(slug);

        assertNotNull(jogo);
        assertEquals(slug, jogo.getSlug());

        assertNotNull(jogo.getRawgId());
        assertNotNull(jogo.getNome());
        assertNotNull(jogo.getDescricao());
        assertNotNull(jogo.getImagem());
        assertNotNull(jogo.getDataLancamento());

        System.out.println("ID: " + jogo.getRawgId());
        System.out.println("Nome: " + jogo.getNome());
        System.out.println("Slug: " + jogo.getSlug());
        System.out.println("Descrição: " + jogo.getDescricao());
        System.out.println("Imagem: " + jogo.getImagem());
        System.out.println("Data: " + jogo.getDataLancamento());
    }

    
}
