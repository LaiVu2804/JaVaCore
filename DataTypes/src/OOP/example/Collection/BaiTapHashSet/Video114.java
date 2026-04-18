package OOP.example.Collection.BaiTapHashSet;

import java.util.HashSet;
import java.util.TreeSet;

public class Video114 {

  public static void hashSet() {

    Product prd1 = new Product(10, "asus", 12.3);
    Product prd2 = new Product(11, "lenovo", 12.34);
    Product prd3 = new Product(12, "msi", 12.35);
    Product prd4 = new Product(13, "dell", 12.36);
    Product prd5 = new Product(10, "asu", 12.3);

    HashSet<Product> hashSet = new HashSet<>();
    hashSet.add(prd1);
    hashSet.add(prd2);
    hashSet.add(prd3);
    hashSet.add(prd4);
    hashSet.add(prd5);

    for (Product p : hashSet) {
      System.out.println(p);
    }
  }

  public static void treeSet() {
    TreeSet<String> treeSet = new TreeSet<>();
    treeSet.add("asus");
    treeSet.add("lenovo");
    treeSet.add("msi");
    treeSet.add("asus");

    System.out.println(treeSet);
  }

  public static void main(String[] args) {

    hashSet();
    treeSet();
  }
}
