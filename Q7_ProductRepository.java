// Q7 — ProductRepository: find by price < value AND category matches
// ------------------------------------------------------------------

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Returns all Products whose price is less than the given value
     * and whose category equals the given string.
     * Uses named parameters :maxPrice and :category.
     */
    @Query("SELECT p FROM Product p WHERE p.price < :maxPrice AND p.category = :category")
    List<Product> findByPriceLessThanAndCategory(
            @Param("maxPrice") double maxPrice,
            @Param("category") String category);
}
