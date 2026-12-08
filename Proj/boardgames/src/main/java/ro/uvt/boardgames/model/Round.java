package ro.uvt.boardgames.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Round {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "round_id")
    private List<Item> items = new ArrayList<>();

    protected Round() {}

    public Round(String name) { this.name = name; }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public List<Item> getItems() { return items; }

    public void addItem(Item item) { items.add(item); }
}