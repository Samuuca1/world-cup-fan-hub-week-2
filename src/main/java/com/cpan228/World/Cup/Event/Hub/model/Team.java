package com.cpan228.World.Cup.Event.Hub.model;

public class Team {

    private Long id;
    private String name;
    private String gender;
    private String confederation;
    private int ranking;
    private String flagUrl;

    public Team() {
    }

    public Team(Long id, String name, String gender, String confederation, int ranking, String flagUrl) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.confederation = confederation;
        this.ranking = ranking;
        this.flagUrl = flagUrl;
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

    public String getGender() {
        return gender;
    }

    public String getConfederation() {
        return confederation;
    }

    public int getRanking() {
        return ranking;
    }

    public String getFlagUrl() {
        return flagUrl;
    }
}
