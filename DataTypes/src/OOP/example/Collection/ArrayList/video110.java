package OOP.example.Collection.ArrayList;


import java.util.ArrayList;

public class video110 {

  public static void main(String[] args) {
    ArrayList<HocSinh> student = new ArrayList<>();

    HocSinh st1 = new HocSinh("lai", "20");
    HocSinh st2 = new HocSinh("hoang", "21");
    HocSinh st3 = new HocSinh("vu", "22");
    HocSinh st4 = new HocSinh("dep", "23");

    student.add(st1);
    student.add(st2);
    student.add(st3);

    for (HocSinh list : student) {
      System.out.println("Ten: " + list.getName() + " ---> Tuoi: " + list.getAge());
    }

    System.out.println("==============================");

    student.add(1, st4);
    for (HocSinh list : student) {
      System.out.println("Ten: " + list.getName() + " ---> Tuoi: " + list.getAge());
    }

    System.out.println("==============================");

    student.remove(0);
    for (HocSinh list : student) {
      System.out.println("Ten: " + list.getName() + " ---> Tuoi: " + list.getAge());
    }

  }

}
