package za.ac.cput.waltons.factory;

import za.ac.cput.waltons.model.Item;

public class ItemFactory {

    public static Item createItem(String itemName, int price, String itemId){

        Item myItem =  new Item.Builder()
                .itemName(itemName)
                .price(price)
                .itemId(itemId)
                .build();

        return myItem;

    }
}
