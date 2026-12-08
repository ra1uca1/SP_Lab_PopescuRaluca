package ro.uvt.boardgames.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.boardgames.model.GameNight;
import ro.uvt.boardgames.repository.GameNightRepository;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ViewController {

    private final GameNightRepository gameNightRepo;

    public ViewController(GameNightRepository gameNightRepo) {
        this.gameNightRepo = gameNightRepo;
    }

    @GetMapping("/gamenights")
    public List<GameNight> viewAll() {
        return gameNightRepo.findAll();
    }
    
    @GetMapping("/gamenights/{id}")
    public GameNight viewOne(@PathVariable Integer id) {
        return gameNightRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GameNight inexistent"));
    }
}