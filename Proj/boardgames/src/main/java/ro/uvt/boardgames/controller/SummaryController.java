package ro.uvt.boardgames.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.boardgames.model.*;
import ro.uvt.boardgames.repository.GameNightRepository;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SummaryController {

    private final GameNightRepository gameNightRepo;

    public SummaryController(GameNightRepository gameNightRepo) {
        this.gameNightRepo = gameNightRepo;
    }

    @GetMapping("/gamenights/{id}/summary")
    public Map<String, Object> summary(@PathVariable Integer id) {
        GameNight night = gameNightRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "GameNight inexistent"));

        int games = 0, rounds = 0, rules = 0, photos = 0;
        int totalPoints = 0, totalMinutes = 0;

        for (Game game : night.getGames()) {
            games++;
            for (Round round : game.getRounds()) {
                rounds++;
                for (Item item : round.getItems()) {
                    if (item instanceof Score s) {
                        totalPoints += s.getPoints();
                    } else if (item instanceof Duration d) {
                        totalMinutes += d.getMinutes();
                    } else if (item instanceof Rule) {
                        rules++;
                    } else if (item instanceof Photo) {
                        photos++;
                    }
                }
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("title", night.getTitle());
        result.put("numberOfGames", games);
        result.put("numberOfRounds", rounds);
        result.put("numberOfRules", rules);
        result.put("numberOfPhotos", photos);
        result.put("totalPoints", totalPoints);
        result.put("totalMinutes", totalMinutes);
        return result;
    }
}