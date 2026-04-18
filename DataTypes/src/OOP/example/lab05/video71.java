package OOP.example.lab05;

public class video71 {

  public static void main(String[] args) {
    Employee epee = new Employee("LaiHoangVu", 22, "SV687887", 123.5);
    Manager boss = new Manager("LaiHoangVu", 22, "SV687887", 123.5, "HaNoi");

    epee.inTroduce();
    boss.calculateSalary();
  }
}
