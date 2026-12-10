package com.expogame.api_expogame.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PlatformsDTO {

    @JsonProperty("platform")
    private PlatformDTO platform;
    @JsonProperty("released_at")
    private LocalDate releasedAt;
    @JsonProperty("requirements_en")
    private String requirementsEn;
    @JsonProperty("requirements_ru")
    private String requirementsRu;

    public PlatformDTO getPlatform() {
        return platform;
    }
    public void setPlatform(PlatformDTO platform) {
        this.platform = platform;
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
