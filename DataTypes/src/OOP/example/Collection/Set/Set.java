package OOP.example.Collection.Set;

import java.util.HashSet;
import java.util.TreeSet;

public class Set {

  public static void HashSet() {
    HashSet<String> hashSet = new HashSet<>();

    hashSet.add("lai");
    hashSet.add("hoang");
    hashSet.add("vu");

    System.out.println(hashSet);
  }

  public static void TreeSet() {
    TreeSet<Integer> treeSet = new TreeSet<>();
    treeSet.add(1);
    treeSet.add(2);
    treeSet.add(3);
    treeSet.add(90);

    System.out.println("TreeSet: " + treeSet);
  }

  public static void main(String[] args) {
    HashSet();
    TreeSet();
  }



}
