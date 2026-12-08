package ro.uvt.boardgames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.boardgames.model.Game;

public interface GameRepository extends JpaRepository<Game, Integer> {
}