package OOP.example.AbtractClass;

public class partTimeEmployee extends Employee {

  private int hoursWorked;
  private double hourlyRate;

  public partTimeEmployee(String department, String name, int hoursWorked, double hourlyRate) {
    super(department, name);
    this.hoursWorked = hoursWorked;
    this.hourlyRate = hourlyRate;
  }

  @Override
  public double calculateSalary() {
    return hourlyRate * hoursWorked;
  }

  @Override
  public void printInfo() {
    System.out.println("Name: " + super.getName() + " || Department: " + super.getDepartment()
        + " || Type: Part-time");
  }

  public int getHoursWorked() {
    return hoursWorked;
  }

  public void setHoursWorked(int hoursWorked) {
    this.hoursWorked = hoursWorked;
  }

  public double getHourlyRate() {
    return hourlyRate;
  }

  public void setHourlyRate(double hourlyRate) {
    this.hourlyRate = hourlyRate;
  }
}
