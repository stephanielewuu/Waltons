package za.ac.cput.waltons.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // 1. Naming my Variables/Members/Attributes
    private int postalCode;
    private String streetName;
    private String city;

    // Constructor

    public Address() {
    }


    // 2. Private constructor so the Address can only be created via the Builder

    private Address(Builder builder){
        this.postalCode = builder.postalCode;
        this.streetName = builder.streetName;
        this.city = builder.city;
    }

    // 3. Getters

    public int getPostalCode() {
        return postalCode;
    }

    public String getStreetName() {
        return streetName;
    }

    public String getCity() {
        return city;
    }

    // 4. Builder

    public static class Builder{
        private int postalCode;
        private String streetName;
        private String city;

        public Builder postalCode(int postalCode){
            this.postalCode = postalCode;
            return this;
        }

        public Builder streetName(String streetName){
            this.streetName = streetName;
            return this;
        }

        public Builder city(String city){
            this.city = city;
            return this;
        }

        // 5. Build Method

        public Address build (){return new Address(this);}
    }
}
