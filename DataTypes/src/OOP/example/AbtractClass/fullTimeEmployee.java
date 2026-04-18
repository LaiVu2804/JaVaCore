package OOP.example.AbtractClass;

public class fullTimeEmployee extends Employee {

  private double monthlySalary;

  public fullTimeEmployee(String department, String name, double monthlySalary) {
    super(department, name);
    this.monthlySalary = monthlySalary;
  }

  @Override
  public double calculateSalary() {
    return monthlySalary;
  }

  @Override
  public void printInfo() {
    System.out.println("Name: " + super.getName() + " || Department: " + super.getDepartment()
        + " || Type: Full-time");
  }

  public double getMonthlySalary() {
    return monthlySalary;
  }

  public void setMonthlySalary(double monthlySalary) {
    this.monthlySalary = monthlySalary;
  }
}
