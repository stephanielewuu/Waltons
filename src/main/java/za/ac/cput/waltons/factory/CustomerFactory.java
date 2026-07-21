package za.ac.cput.waltons.factory;

import za.ac.cput.waltons.model.Customer;

public class CustomerFactory {

    public static Customer createCustomer(int phoneNumber){

        // add conditions

        Customer myCustomer = new Customer.Builder()
                .phoneNumber(phoneNumber)
                .build();

        return myCustomer;
    }
}
