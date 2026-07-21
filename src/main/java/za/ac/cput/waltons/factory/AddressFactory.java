package za.ac.cput.waltons.factory;

import za.ac.cput.waltons.model.Address;

public class AddressFactory {

    public static Address createAddress(int postalCode, String streetName, String city){

        if (postalCode % 2 != 0){
            return null;
        }

//        if (streetName )
       Address myAddress = new Address.Builder()
               .postalCode(postalCode)
               .streetName(streetName)
               .city(city)
               .build();

        return myAddress;
    }
}
