package za.ac.cput.waltons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.waltons.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
