package lesson1.abtractClass;

public class PartTimeEmployee extends Employee {

  public int hoursWorked;
  public double hourlyRate;

  public PartTimeEmployee(String name, String department, int hoursWorked, double hourlyRate) {
    super(name, department);
    this.hoursWorked = hoursWorked;
    this.hourlyRate = hourlyRate;
  }

  @Override
  public double calculateSalary() {
    return hoursWorked * hourlyRate;
  }

  @Override
  public void printInfo() {
    System.out.println("Ten nhan vien partTime: " + super.name + "---> Deparment: " + super.department);
  }
}
