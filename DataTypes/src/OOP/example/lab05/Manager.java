package OOP.example.lab05;

public class Manager extends Employee {

  String department;

  public Manager(String name, int age, String employeeID, double salary, String department) {
    super(name, age, employeeID, salary);
    this.department = department;
  }

  @Override
  public void inTroduce() {
    System.out.println("name: " + super.name + " age: " + super.age + " ID: " + super.employeeID);
  }

  public void calculateSalary() {
    System.out.println("salary: " + this.salary + " department: " + this.department);
  }
}
