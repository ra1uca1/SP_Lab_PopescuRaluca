package ro.uvt.boardgames.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.boardgames.model.*;
import ro.uvt.boardgames.repository.ItemRepository;
import ro.uvt.boardgames.repository.RoundRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/rounds/{roundId}")
public class ItemController {

    private final RoundRepository roundRepo;
    private final ItemRepository itemRepo;

    public ItemController(RoundRepository roundRepo, ItemRepository itemRepo) {
        this.roundRepo = roundRepo;
        this.itemRepo = itemRepo;
    }

    @PostMapping("/rules")
    public Item addRule(@PathVariable Integer roundId, @RequestBody Map<String, String> body) {
        return attach(roundId, new Rule(body.get("text")));
    }

    @PostMapping("/photos")
    public Item addPhoto(@PathVariable Integer roundId, @RequestBody Map<String, String> body) {
        return attach(roundId, new Photo(body.get("url")));
    }

    @PostMapping("/scores")
    public Item addScore(@PathVariable Integer roundId, @RequestBody Map<String, String> body) {
        return attach(roundId, new Score(body.get("player"), Integer.valueOf(body.get("points"))));
    }

    @PostMapping("/durations")
    public Item addDuration(@PathVariable Integer roundId, @RequestBody Map<String, String> body) {
        return attach(roundId, new Duration(Integer.valueOf(body.get("minutes"))));
    }

    private Item attach(Integer roundId, Item item) {
        Round round = roundRepo.findById(roundId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Round inexistent"));
        Item saved = itemRepo.save(item);
        round.addItem(saved);
        roundRepo.save(round);
        return saved;
    }
}