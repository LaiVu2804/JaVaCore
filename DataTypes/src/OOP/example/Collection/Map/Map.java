package OOP.example.Collection.Map;

import java.util.HashMap;
import java.util.TreeMap;

public class Map {

  public static void hashMap(){
    HashMap<Integer, String> hashMap = new HashMap<>();
    hashMap.put(12,"asus");
    hashMap.put(2,"lenovo");
    hashMap.put(355,"dell");
    hashMap.put(4,"qua");
    hashMap.put(400,"qua");

    System.out.println(hashMap);
  }

  public static void treeMap(){
    TreeMap<Integer,String> treeMap = new TreeMap<>();
    treeMap.put(12,"asus");
    treeMap.put(2,"lenovo");
    treeMap.put(355,"dell");
    treeMap.put(4,"qua");
    treeMap.put(400,"qua");

    System.out.println(treeMap);
  }

  public static void main(String[] args) {
    treeMap();
  }
}
