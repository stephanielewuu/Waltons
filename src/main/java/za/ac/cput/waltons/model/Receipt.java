package za.ac.cput.waltons.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Receipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // 1. Name Variables/Attributes/Members
    private Long id;
    private String itemsBought;
    private String date;

    // 2. Constructors for build
    private Receipt(Builder builder){
        this.itemsBought = builder.itemsBought;
        this.date = builder.date;
    }

    public Receipt() {

    }

    //3. Getters

    public String getItemsBought() {
        return itemsBought;
    }

    public String getDate() {
        return date;
    }

    // 4. Builder
    public static class Builder{
        private String itemsBought;
        private String date;

        public Builder itemsBought(String itemsBought){
            this.itemsBought = itemsBought;
            return this;
        }

        public Builder date(String date){
            this.date = date;
            return this;
        }

        //5. Build Method
        public Receipt build(){return new Receipt(this);}
    }
}
