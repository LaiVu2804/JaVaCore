package lesson1.abtractClass;

public class FullTimeEmployee extends Employee {

  public double monthlySalary;

  public FullTimeEmployee(String name, String department, double monthlySalary) {
    super(name, department);
    this.monthlySalary = monthlySalary;
  }

  public double getMonthlySalary() {
    return monthlySalary;
  }

  public void setMonthlySalary(double monthlySalary) {
    this.monthlySalary = monthlySalary;
  }

  @Override
  public double calculateSalary() {
    return monthlySalary;
  }

  @Override
  public void printInfo() {
    System.out.println("Ten nhan vien fullTime: " + super.name + "---> Deparment: " + super.department);
  }
}
