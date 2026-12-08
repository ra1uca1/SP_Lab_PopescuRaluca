
package ro.uvt.boardgames.model;

import jakarta.persistence.Entity;

@Entity
public class Duration extends Item {
    private Integer minutes;

    protected Duration() {}

    public Duration(Integer minutes) { this.minutes = minutes; }

    public Integer getMinutes() { return minutes; }
}