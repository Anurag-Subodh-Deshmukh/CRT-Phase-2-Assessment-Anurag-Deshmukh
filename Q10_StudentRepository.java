// Q10 — Spring Data JPA Derived Query Methods for Student
// --------------------------------------------------------
// Entity: Student { name, email, city }
// No @Query used — method names drive query generation.

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // (a) Find by city
    List<Student> findByCity(String city);

    // (b) Find by name AND city
    List<Student> findByNameAndCity(String name, String city);

    // (c) Find by email containing a keyword (case-sensitive LIKE %keyword%)
    List<Student> findByEmailContaining(String keyword);

    // (d) Count students in a city
    long countByCity(String city);
}
