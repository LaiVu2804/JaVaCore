package OOP.example.AbtractClass;

public class video80 {

  public static void main(String[] args) {
    fullTimeEmployee full = new fullTimeEmployee("HaNoi", "LaiHoangVu", 14000);
    partTimeEmployee part = new partTimeEmployee("DaNang", "BaoTram", 1, 1.25);

    Employee[] listEmployees = {full, part};

    for (Employee e : listEmployees) {
      e.printInfo();
      System.out.println("Salary: " + e.calculateSalary());
    }

  }

}
