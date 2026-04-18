package OOP.example.superClass;

public class Vehicle {

  String brand;
  int year;

  public Vehicle(String brand, int year) {
    this.brand = brand;
    this.year = year;
  }

  public void inFor() {
    System.out.println(this.brand + " is in for " + this.year);
  }
}
