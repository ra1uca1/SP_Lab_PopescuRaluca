package ro.uvt.boardgames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.boardgames.model.Item;

public interface ItemRepository extends JpaRepository<Item, Integer> {
}