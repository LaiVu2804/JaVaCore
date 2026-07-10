package OOP.example.Generics.TotalExam;

import java.util.List;

public class InventoryUtils {
    public static  void printItemInfo(InventoryItems<?> item) {
        System.out.println("Item ID: " + item.getId());
        System.out.println("Item Name: " + item.getName());
        System.out.println("Item Price: " + item.getPrice());
    }

    public static void printName(List<InventoryItems<?>> names) {

        for(InventoryItems<?> name : names){
            System.out.println(name.getName());
        }
    }

    public static double calculateTotalPrice(List<InventoryItems<?>> items) {
        double sum = 0;
        for (InventoryItems<?> item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

}
