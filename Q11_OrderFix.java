// Q11 — N+1 Problem: 11 queries for 10 orders
// --------------------------------------------
// Problem name: N+1 Query Problem
//
// Line that causes it:
//   System.out.println(o.getItems().size());
//   — getItems() triggers a lazy SELECT for each Order individually.
//
// One-line fix: use JOIN FETCH in the repository query (see below).

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Fix: eagerly load items in one JOIN query instead of N separate queries.
    @Query("SELECT o FROM Order o JOIN FETCH o.items")
    List<Order> findAllWithItems();
}


// Fixed usage:
//
// List<Order> orders = orderRepo.findAllWithItems();  // 1 query total
// for (Order o : orders) {
//     System.out.println(o.getItems().size());        // no extra queries fired
// }
