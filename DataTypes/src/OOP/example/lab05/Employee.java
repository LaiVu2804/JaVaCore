package OOP.example.lab05;

public class Employee extends Person {

  String employeeID;
  Double salary;

  public Employee(String name, int age, String employeeID, double salary) {
    super(name, age);
    this.employeeID = employeeID;
    this.salary = salary;
  }

  @Override
  public void inTroduce() {
    System.out.println(
        "name: " + super.name + " >>age: " + super.age + " >>ID: " + this.employeeID);
  }
}
