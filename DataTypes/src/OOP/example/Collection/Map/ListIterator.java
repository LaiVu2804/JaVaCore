package OOP.example.Collection.Map;

import java.util.ArrayList;

public class ListIterator {

  public static void demoListIterator() {
    ArrayList<Integer> nums = new ArrayList<>();
    nums.add(10);
    nums.add(277);
    nums.add(30754);
    nums.add(4045);
    nums.add(503283);

    java.util.ListIterator<Integer> li = nums.listIterator();

    System.out.println("Duyệt xuôi:");
    while (li.hasNext()) {
      System.out.print(li.next()+"  ");
    }

    System.out.println();

    System.out.println("Duyệt ngược:");
    while (li.hasPrevious()) {
      System.out.print(li.previous()+"  ");
    }

    // Thêm phần tử 25 vào sau 20
    li = nums.listIterator();
    while (li.hasNext()) {
      if (li.next() == 30754) {
        li.add(25); // Thêm sau 20
      }
    }
    System.out.println();
    System.out.println("Sau khi thêm 25: " + nums);
  }

  public static void main(String[] args) {
    demoListIterator();
  }

}
