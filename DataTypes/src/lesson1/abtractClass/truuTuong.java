package lesson1.abtractClass;

public class truuTuong {

  public static void main(String[] args) {
    FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("John", "Doe", 30000);
    PartTimeEmployee partTimeEmployee = new PartTimeEmployee("LaiVu","ctyABC",10,0.7);



    Employee [] vu = {fullTimeEmployee,partTimeEmployee};
    for (Employee e : vu) {
      e.printInfo();
      System.out.println("Salary: " + e.calculateSalary());
    }
  }
}
