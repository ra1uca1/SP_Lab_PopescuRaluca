package ro.uvt.boardgames.model;

import jakarta.persistence.Entity;

@Entity
public class Score extends Item {
    private Integer points;

    protected Score() {}

    public Score(Integer points) { this.points = points; }

    public Integer getPoints() { return points; }
}