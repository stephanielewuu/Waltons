package za.ac.cput.waltons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.waltons.model.Receipt;

public interface ReceiptRepository extends JpaRepository<Receipt, Long> {
}
