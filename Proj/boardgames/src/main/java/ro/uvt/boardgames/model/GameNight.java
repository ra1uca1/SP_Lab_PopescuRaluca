package ro.uvt.boardgames.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class GameNight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "game_night_id")
    private List<Game> games = new ArrayList<>();

    protected GameNight() {}

    public GameNight(String title) { this.title = title; }

    public Integer getId() { return id; }
    public String getTitle() { return title; }
    public List<Game> getGames() { return games; }

    public void addGame(Game game) { games.add(game); }
}