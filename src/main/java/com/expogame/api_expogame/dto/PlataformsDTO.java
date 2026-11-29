package com.expogame.api_expogame.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PlataformsDTO {

    @JsonProperty("platform")
    private PlataformDTO plataform;
    @JsonProperty("released_at")
    private LocalDate releasedAt;
    @JsonProperty("requirements_en")
    private String requirementsEn;
    @JsonProperty("requirements_ru")
    private String requirementsRu;

    public PlataformDTO getPlataform() {
        return plataform;
    }
    public void setPlataform(PlataformDTO plataform) {
        this.plataform = plataform;
    }

    public LocalDate getReleasedAt() {
        return releasedAt;
    }
    public void setReleasedAt(LocalDate releasedAt) {
        this.releasedAt = releasedAt;
    }
    public String getRequirementsEn() {
        return requirementsEn;
    }
    public void setRequirementsEn(String requirementsEn) {
        this.requirementsEn = requirementsEn;
    }
    public String getRequirementsRu() {
        return requirementsRu;
    }
    public void setRequirementsRu(String requirementsRu) {
        this.requirementsRu = requirementsRu;
    }

}
