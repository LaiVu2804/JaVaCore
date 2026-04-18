package OOP.example.AbtractClass;

public abstract class Employee {

  private String name;
  private String department;

  public Employee(String department, String name) {
    this.department = department;
    this.name = name;
  }

  abstract double calculateSalary();

  public void printInfo() {
    System.out.println("Name: " + this.name + " Department: " + this.department);
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }
}
