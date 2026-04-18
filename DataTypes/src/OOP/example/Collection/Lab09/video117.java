package OOP.example.Collection.Lab09;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class video117 {

  public static void yeuCau1() {

    TreeSet<Member> members = new TreeSet<>();
    Member member1 = new Member("vuu", "SN01", 14);
    Member member2 = new Member("hoang", "SN02", 26);
    Member member3 = new Member("au", "SN03", 90);
    Member member4 = new Member("dep", "SN04", 90);
    Member member5 = new Member("zai", "SN05", 90);

    members.add(member1);
    members.add(member2);
    members.add(member3);
    members.add(member4);
    members.add(member5);

    for (Member member : members) {
      System.out.println(member);
    }
  }

  public static void yeuCau2() {
    HashMap<Integer, Integer> pointMap = new HashMap<>();
    pointMap.put(1, 153);
    pointMap.put(2, 2325);
    pointMap.put(3, 3235);
    pointMap.put(4, 367);

    if (pointMap.containsKey(1)) {
      int currentPoint = pointMap.get(1);
      pointMap.put(1, currentPoint + 10);
    }

    System.out.println("Danh sach diem thuong: ");
    for (Map.Entry<Integer, Integer> entry : pointMap.entrySet()) {
      System.out.println("ID: " + entry.getKey() + " ---> Point: " + entry.getValue());
    }
  }

  public static void yeuCau3() {
    TreeMap<Integer, String> members = new TreeMap<>();
    members.put(1, "lai");
    members.put(109, "hoang");
    members.put(18, "vu");
    members.put(111, "hi hi");

    for (Map.Entry<Integer, String> entry : members.entrySet()) {
      System.out.println("ID: " + entry.getKey() + " --->NameMap: " + entry.getValue());
    }

  }

  public static void main(String[] args) {
    yeuCau1();
    yeuCau2();
    yeuCau3();
  }
}
