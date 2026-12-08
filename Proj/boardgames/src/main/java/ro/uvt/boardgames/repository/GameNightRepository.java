package ro.uvt.boardgames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.boardgames.model.GameNight;

public interface GameNightRepository extends JpaRepository<GameNight, Integer> {
}