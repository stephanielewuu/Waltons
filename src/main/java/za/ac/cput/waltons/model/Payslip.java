package za.ac.cput.waltons.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Payslip {

    // 1. Naming variables/Attributes/Members
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String payDate;
    private double amount;
    private Long employeeId;

    // 2. Private Constructor so the Receipt can only be created via the Builder

    private Payslip (Builder builder){
        this.payDate = builder.payDate;
        this.amount = builder.amount;
        this.employeeId = builder.employeeId;
    }

    public Payslip() {

    }

    // 3. Getters

    public String getPayDate() {
        return payDate;
    }

    public double getAmount() {
        return amount;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    // 4. Builder

    public static class Builder {

        private String payDate;
        private double amount;
        private Long employeeId;

        public Builder payDate(String payDate) {
            this.payDate = payDate;
            return this;
        }

        public Builder amount(double amount) {
            this.amount = amount;
            return this;
        }

        public Builder employeeId(Long employeeId) {
            this.employeeId = employeeId;
            return this;
        }

        // 5. Build Method

        public Payslip build(){return new Payslip(this);}
    }
}
