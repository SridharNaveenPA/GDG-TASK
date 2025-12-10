package GDG.ITEM.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import GDG.ITEM.Entity.*;
import java.lang.Long;
public interface ItemRepository extends JpaRepository<Item, Long> {
}
