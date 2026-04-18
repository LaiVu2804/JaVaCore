package OOP.example;

public class DetailsAllClass {

  public static void main(String[] args) {
    Student laivu = new Student();

    laivu.onThi();

    int testSum = laivu.sum(100, 200);
    System.out.println("testSum = " + testSum);

    //
    Employee nhanvien = new Employee("LaiHoangVu", 1000);
    Employee nhanvien2 = new Employee("LaiHoangVu", 2000);

    System.out.println("nhanvien: " + nhanvien.name + "-->Salary = " + nhanvien.salary);
    System.out.println("nhanvien: " + nhanvien2.name + "-->Salary = " + nhanvien2.salary);

    //
    Product sp = new Product("candy", 123.4);
    sp.disPlay();
  }
}
