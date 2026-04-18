package OOP.example.InnerClass;

import OOP.example.InnerClass.Person.IDCard;

public class video91 {

  public static void main(String[] args) {
    Person laivu = new Person("LaiHoangVu");
    System.out.println("Ten cua ban la: " + laivu.getName());

//    Person.IDCard myData = laivu.new IDCard("12345","0877");
    Person.IDCard myData = new Person.IDCard("1234", "0352");

    System.out.println("cccd la: " + myData.getCccd());
    System.out.println("cccd la: " + myData.getSoID());

  }
}
