package OOP.example.Override;

public class video67 {

  public static void main(String[] args) {
    Employee emp = new Employee("An", 1, 1000);
    Manager mgr = new Manager("Binh", "vu", 2000, 12345);
    Programmer prg = new Programmer("lai", 1, 456, "hoang", "vu");

    System.out.println("Employee salary: " + emp.calculateSalary());
    System.out.println("Manager salary: " + mgr.calculateSalary());
    System.out.println("Programmer salary: " + prg.calculateSalary());
  }
}
