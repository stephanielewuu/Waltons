package za.ac.cput.waltons.factory;

import za.ac.cput.waltons.model.Receipt;

public class ReceiptFactory {

    public static Receipt craeteReceipt(String itemsBought, String date){

        Receipt myReceipt = new Receipt.Builder()
                .itemsBought(itemsBought)
                .date(date)
                .build();

        return myReceipt;
    }
}
