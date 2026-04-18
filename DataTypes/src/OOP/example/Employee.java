package OOP.example;

public class Employee {

  String name;
  double salary;


  void showInfor() {
    System.out.println("name: " + name + " salary: " + salary);
  }

  public Employee() {
  }

  public Employee(String name, double salary) {
    this.name = name;
    this.salary = salary;
  }
}
