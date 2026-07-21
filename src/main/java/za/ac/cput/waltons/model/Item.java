package za.ac.cput.waltons.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // 1. Naming our Members/Variables/Attributes
    private String itemName;
    private int price;
    private String itemId;

    // Private constructor so the item can only be created via the Builder
    private Item(Builder builder){
        this.itemName = builder.itemName;
        this.price = builder.price;
        this.itemId = builder.itemId;
    }

    public Item() {

    }

    // 2. Our Getters
    public String getItemName() {
        return itemName;
    }

    public int getPrice() {
        return price;
    }

    public String getItemId() {
        return itemId;
    }

    // 3. Builder
    public static class Builder{
        private String itemName;
        private int price;
        private String itemId;

        public Builder itemName(String itemName){
            this.itemName = itemName;
            return this;
        }

        public Builder price(int price){
             this.price = price;
             return  this;
        }

        public Builder itemId(String itemId){
            this.itemId = itemId;
            return this;
        }

        /** 4. Build Method
         We want to write a method that returns the outer class
         All Builder methods are PUBLIC !!!
         Called an access modifier ^^
         1. Access modifier   2. Return type   3. Method name    4. (input parameters)   5. Open your braces
         */

        public Item build(){
            return new Item(this);
        }
    }
}
