package za.ac.cput.waltons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.waltons.model.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
