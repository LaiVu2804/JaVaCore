package OOP.example.Generics.TotalExam;

import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {
        InventoryItems<?> sp1 = new InventoryItems<>(6, "LaiHoangVu", 100000.6);
        InventoryItems<?> sp2 = new InventoryItems<>(5, "LaiHoangVu1", 100000.7);
        InventoryItems<?> sp3 = new InventoryItems<>(6, "LaiHoangVu2", 100000.8);

        InventoryUtils.printItemInfo(sp1);
        InventoryUtils.printItemInfo(sp2);
        InventoryUtils.printItemInfo(sp3);

        List<InventoryItems<?>> arr = new ArrayList<>();
        arr.add(sp1);
        arr.add(sp2);
        arr.add(sp3);

        System.out.println("Total prices: " + InventoryUtils.calculateTotalPrice(arr));

        List<InventoryItems<?>> names = new ArrayList<>();
        names.add(sp1);
        names.add(sp2);
        names.add(sp3);

        InventoryUtils.printName(names);
    }

}
