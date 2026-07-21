package za.ac.cput.waltons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.waltons.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
