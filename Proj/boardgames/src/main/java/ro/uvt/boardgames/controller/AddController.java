package ro.uvt.boardgames.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.boardgames.model.Game;
import ro.uvt.boardgames.model.GameNight;
import ro.uvt.boardgames.model.Round;
import ro.uvt.boardgames.repository.GameNightRepository;
import ro.uvt.boardgames.repository.GameRepository;
import ro.uvt.boardgames.repository.RoundRepository;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AddController {

    private final GameNightRepository gameNightRepo;
    private final GameRepository gameRepo;
    private final RoundRepository roundRepo;

    public AddController(GameNightRepository gameNightRepo,
                         GameRepository gameRepo,
                         RoundRepository roundRepo) {
        this.gameNightRepo = gameNightRepo;
        this.gameRepo = gameRepo;
        this.roundRepo = roundRepo;
    }

    @PostMapping("/gamenights")
    public GameNight addGameNight(@RequestBody Map<String, String> body) {
        return gameNightRepo.save(new GameNight(body.get("title")));
    }

    @PostMapping("/gamenights/{id}/games")
    public Game addGame(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        GameNight night = gameNightRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GameNight inexistent"));
        Game game = gameRepo.save(new Game(body.get("name")));
        night.addGame(game);
        gameNightRepo.save(night);
        return game;
    }
    
    @PostMapping("/games/{id}/rounds")
    public Round addRound(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        Game game = gameRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game inexistent"));
        Round round = roundRepo.save(new Round(body.get("name")));
        game.addRound(round);
        gameRepo.save(game);
        return round;
    }
}