// Q8 — N+1 Query Problem: fix using JOIN FETCH
// ---------------------------------------------
// Concept explanation is in README.txt.
//
// The fix: override findAll() (or create a custom method) in the
// OrderRepository using JOIN FETCH so that orders and their items
// are loaded in a single SQL query.

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Without this, calling findAll() + o.getItems() in a loop = N+1 queries.
    // JOIN FETCH tells Hibernate to load Order and its items together in ONE query.
    @Query("SELECT o FROM Order o JOIN FETCH o.items")
    List<Order> findAllWithItems();
}


// Usage (replaces the original loop):
//
// List<Order> orders = orderRepo.findAllWithItems();  // single SQL query
// for (Order o : orders) {
//     System.out.println(o.getItems().size());        // no extra queries
// }
