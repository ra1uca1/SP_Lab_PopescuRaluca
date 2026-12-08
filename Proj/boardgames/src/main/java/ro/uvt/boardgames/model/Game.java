package ro.uvt.boardgames.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "game_id")
    private List<Round> rounds = new ArrayList<>();

    protected Game() {}

    public Game(String name) { this.name = name; }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public List<Round> getRounds() { return rounds; }

    public void addRound(Round round) { rounds.add(round); }
}