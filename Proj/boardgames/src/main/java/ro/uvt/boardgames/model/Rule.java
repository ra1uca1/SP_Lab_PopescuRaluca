package ro.uvt.boardgames.model;

import jakarta.persistence.Entity;

@Entity
public class Rule extends Item {
    private String text;

    protected Rule() {}

    public Rule(String text) { this.text = text; }

    public String getText() { return text; }
}