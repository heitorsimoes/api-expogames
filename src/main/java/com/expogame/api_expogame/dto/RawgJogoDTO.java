package com.expogame.api_expogame.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawgJogoDTO {
    
    @JsonProperty("id")
    private Long rawgId;
    @JsonProperty("name")
    private String nome;
    @JsonProperty("released")
    private LocalDate dataLancamento;
    @JsonProperty("background_image")
    private String imagem;
    @JsonProperty("genres")
    private List<GenresDTO> genres;
    @JsonProperty("platforms")
    private List<PlataformsDTO> platforms;

    public Long getRawgId() {
        return rawgId;
    }
    public void setRawgId(Long rawgId) {
        this.rawgId = rawgId;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LocalDate getDataLancamento() {
        return dataLancamento;
    }
    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }
    public String getImagem() {
        return imagem;
    }
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
    public List<GenresDTO> getGenres() {
        return genres;
    }
    public void setGenres(List<GenresDTO> genres) {
        this.genres = genres;
    }
    public List<PlataformsDTO> getPlatforms() {
        return platforms;
    }
    public void setPlatforms(List<PlataformsDTO> platforms) {
        this.platforms = platforms;
    }

}
