package OOP.example.Override;

public class Programmer extends Employee {

  private String firstName;
  private String lastName;

  public Programmer(String name, int id, double salary, String firstName, String lastName) {
    super(name, id, salary);
    this.firstName = firstName;
    this.lastName = lastName;
  }

  @Override
  public double calculateSalary() {
    return getSalary() * 1.2;
  }
}
