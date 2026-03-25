package com.project.hueheavy.dto;

import com.project.hueheavy.model.Finish;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class FormulaRequest {

    @NotBlank(message = "Name must no be blank")
    private String name;

    @NotBlank(message = "Artist must not be blank")
    private String artist;

    @NotNull(message = "Finish must not be null (value values: MATTE, GLOSS, SATIN")
    private Finish finish;

    @NotEmpty(message = "Formula must have at least one component")
    @Valid
    private List<FormulaComponentDto> components;

    public FormulaRequest() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public Finish getFinish() {
        return finish;
    }

    public void setFinish(Finish finish) {
        this.finish = finish;
    }

    public List<FormulaComponentDto> getComponents() {
        return components;
    }

    public void setComponents(List<FormulaComponentDto> components) {
        this.components = components;
    }

}
