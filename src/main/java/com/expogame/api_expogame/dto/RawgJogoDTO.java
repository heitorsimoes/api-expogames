package com.expogame.api_expogame.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawgJogoDTO {
    
    @JsonProperty("id")
    private Integer rawgId;
    @JsonProperty("slug")
    private String slug;
    @JsonProperty("name")
    private String nome;
    @JsonProperty("description")
    private String descricao;
    @JsonProperty("released")
    private LocalDate dataLancamento;
    @JsonProperty("background_image")
    private String imagem;
    @JsonProperty("genres")
    private List<GenresDTO> genres;
    @JsonProperty("platforms")
    private List<PlatformsDTO> platforms;

    public Integer getRawgId() {
        return rawgId;
    }
    public void setRawgId(Integer rawgId) {
        this.rawgId = rawgId;
    }

    public String getSlug() {
        return slug;
    }
    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public String getDescricao(){
        return this.descricao;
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
    public List<PlatformsDTO> getPlatforms() {
        return platforms;
    }
    public void setPlatforms(List<PlatformsDTO> platforms) {
        this.platforms = platforms;
    }

}
