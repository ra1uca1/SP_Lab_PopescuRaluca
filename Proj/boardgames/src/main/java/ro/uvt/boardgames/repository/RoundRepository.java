package ro.uvt.boardgames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.boardgames.model.Round;

public interface RoundRepository extends JpaRepository<Round, Integer> {
}