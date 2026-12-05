package starter.boot.livecoding.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import starter.boot.livecoding.model.Item;

import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    boolean existsByNameIgnoreCase(String name);

    Item findItemByName(String name);

    Item save(Item item);

    Optional<Item> findByName(String name);

    void deleteByName(String name);
}
