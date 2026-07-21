package za.ac.cput.waltons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.waltons.model.Payslip;

public interface PayslipRepository extends JpaRepository<Payslip, Long> {
}
