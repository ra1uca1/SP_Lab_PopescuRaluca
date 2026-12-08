package ro.uvt.boardgames.model;

import jakarta.persistence.Entity;

@Entity
public class Score extends Item {
    private String playerName;
    private Integer points;

    protected Score() {}

    public Score(String playerName, Integer points) {
        this.playerName = playerName;
        this.points = points;
    }

    public String getPlayerName() { return playerName; }

    public Integer getPoints() { return points; }
}