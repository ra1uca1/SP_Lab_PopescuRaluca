package ro.uvt.boardgames.model;

import jakarta.persistence.Entity;

@Entity
public class Photo extends Item {
    private String url;

    protected Photo() {}

    public Photo(String url) { this.url = url; }

    public String getUrl() { return url; }
}