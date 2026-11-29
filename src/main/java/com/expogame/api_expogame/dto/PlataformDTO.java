package com.expogame.api_expogame.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PlataformDTO {

    @JsonProperty("id")
    private Integer id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("slug")
    private String slug;
    @JsonProperty("image")
    private String image;
    @JsonProperty("year_end")
    private Integer yearEnd;
    @JsonProperty("year_start")
    private Integer yearStart;
    @JsonProperty("games_count")
    private Integer gamesCount;
    @JsonProperty("image_background")
    private String imageBackground;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSlug() {
        return slug;
    }
    public void setSlug(String slug) {
        this.slug = slug;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public Integer getYearEnd() {
        return yearEnd;
    }
    public void setYearEnd(Integer yearEnd) {
        this.yearEnd = yearEnd;
    }
    public Integer getYearStart() {
        return yearStart;
    }
    public void setYearStart(Integer yearStart) {
        this.yearStart = yearStart;
    }
    public Integer getGamesCount() {
        return gamesCount;
    }
    public void setGamesCount(Integer gamesCount) {
        this.gamesCount = gamesCount;
    }
    public String getImageBackground() {
        return imageBackground;
    }
    public void setImageBackground(String imageBackground) {
        this.imageBackground = imageBackground;
    }
}
