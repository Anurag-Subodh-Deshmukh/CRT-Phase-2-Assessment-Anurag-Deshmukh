-- Q9 — Second Highest Salary
-- ============================================================

-- Part 1: Pure SQL (subquery approach)
-- Find the second highest salary from table employees(id, name, salary).

SELECT MAX(salary) AS second_highest_salary
FROM employees
WHERE salary < (SELECT MAX(salary) FROM employees);

-- Alternative using LIMIT/OFFSET (MySQL / PostgreSQL):
-- SELECT DISTINCT salary FROM employees ORDER BY salary DESC LIMIT 1 OFFSET 1;


-- ============================================================
-- Part 2: JPQL @Query method in a JPA Repository
-- (placed in a Java comment below; add to EmployeeRepository)
-- ============================================================

/*
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // JPQL equivalent of the subquery approach.
    // MAX(e.salary) WHERE salary is less than the overall maximum.
    @Query("SELECT MAX(e.salary) FROM Employee e WHERE e.salary < " +
           "(SELECT MAX(e2.salary) FROM Employee e2)")
    Double findSecondHighestSalary();
}
*/
