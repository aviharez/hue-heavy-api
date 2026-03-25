package com.project.hueheavy.dto;

import com.project.hueheavy.model.Finish;

import java.util.List;

public class FormulaResponse {

    private Long id;
    private String name;
    private String artist;
    private Finish finish;
    private List<FormulaComponentDto> components;

    public FormulaResponse() {}

    public FormulaResponse(Long id, String name, String artist, Finish finish, List<FormulaComponentDto> components) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.finish = finish;
        this.components = components;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
