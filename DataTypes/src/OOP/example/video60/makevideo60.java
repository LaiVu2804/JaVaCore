package OOP.example.video60;

import OOP.example.model.Employee;

public class makevideo60 {

  public static void main(String[] args) {
    Employee nv = new Employee("LaiHoangVu", "abc", 123, "bca", 23);
    if (nv.getSalary() > 0) {
      nv.setSalary(nv.getSalary() * 0.15);
    }
    System.out.println(
        "Ten nv: " + nv.getName() + "-->cong ty: " + nv.getCompany() + "-->Luong: " + nv.getSalary()
            + "-->Can ho: " + nv.getDepartment() + "-->tuoi: " + nv.getAge());
  }
}
