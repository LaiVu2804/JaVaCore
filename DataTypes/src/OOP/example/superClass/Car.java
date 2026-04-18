package OOP.example.superClass;

public class Car extends Vehicle {

  String type;

  public Car(String type, String brand, int year) {
    super(brand, year); //phai ghi len tren
    this.type = type;
  }

  public void inFor() {
    System.out.println(this.type + " is in for " + this.year + " >>>brand: " + this.brand);
  }

  public void test() {
    this.inFor(); //goi class con
    super.inFor();  //goi class cha
  }
}
