package za.ac.cput.waltons.model;

import jakarta.persistence.*;
import org.jspecify.annotations.NonNull;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(unique = true)
    private int phoneNumber;

    private Customer (Builder builder){
        this.phoneNumber = builder.phoneNumber;
    }

    public Customer() {

    }

// Getters

    public Long getCustomerId() {
        return customerId;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    //Builder
    public static class Builder {
    private String customerId;
    private int phoneNumber;

        public Builder phoneNumber(int phoneNumber){
        this.phoneNumber = phoneNumber;
        return this;
    }

    // Build Method
        public Customer build(){return  new Customer(this);}
    }
}
