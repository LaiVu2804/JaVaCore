
package OOP.example.Generics;

public class Video121 {

  public static <T> void printArr(T[] array) {
    for (T element : array) {
      System.out.print(element + " ");
    }
  }

  public static void main(String[] args) {
    InventoryItem<Integer> custom = new InventoryItem<>(0, "LaiHoangVu");
    InventoryItem<Double> custom2 = new InventoryItem<>(1.5, "LaiHoangVu");
    InventoryItem<String> custom3 = new InventoryItem<>("SN001", "LaiHoangVu");

    System.out.println("custom1: " + custom);
    System.out.println("custom2: " + custom2);
    System.out.println("custom3: " + custom3);

    String[] name = { "LaiHoangVu", "TranDucVan", "TranManhHung", "NguyenHoaiNam",
        "NguyenVietQuang" };
    Integer[] so = { 0, 1, 2, 3, 4, 5 };

    printArr(name);
    printArr(so);
  }
}
