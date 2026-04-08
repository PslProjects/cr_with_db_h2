package com.Crud.Advanced.repositories;

//import com.example.employeecrud.entity.Employee;
import com.Crud.Advanced.entities.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // ✅ Custom JPQL query (khud likhi) — department wale employees
    @Query("SELECT e FROM Employee e WHERE e.department = :dept ORDER BY e.salary DESC")
    List<Employee> findByDepartmentOrderedBySalary(@Param("dept") String department);

    // ✅ Native SQL query — Second Largest Salary (nativeQuery = true)
    @Query(
        value = "SELECT MAX(salary) FROM employees WHERE salary < (SELECT MAX(salary) FROM employees)",
        nativeQuery = true
    )
    Double findSecondLargestSalary();

    // ✅ Native SQL — Department wise avg salary
    @Query(
        value = "SELECT department, AVG(salary) as avg_sal FROM employees GROUP BY department ORDER BY avg_sal DESC",
        nativeQuery = true
    )
    List<Object[]> findDepartmentWiseAvgSalary();

    // Built-in derived method (ek do rakhne padenge)
    Optional<Employee> findByEmail(String email);
    boolean existsByEmail(String email);
}