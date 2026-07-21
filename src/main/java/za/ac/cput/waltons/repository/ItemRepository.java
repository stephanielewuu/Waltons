package za.ac.cput.waltons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.waltons.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
