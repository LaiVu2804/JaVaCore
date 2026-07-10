package OOP.example.Override;

public class Employee {

  private String name;
  private int id;
  private double salary;

  public double calculateSalary() {
    return salary;
  }

  public Employee(String name, int id, double salary) {
    this.name = name;
    this.id = id;
    this.salary = salary;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public double getSalary() {
    return salary;
  }

  public void setSalary(double salary) {
    this.salary = salary;
  }

  public static void main(String[] args) {
    Employee e = new Employee("Jim", 22, 30000);
    System.out.println(e);
  }
}
