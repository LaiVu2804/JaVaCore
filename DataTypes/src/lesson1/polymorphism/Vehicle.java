package lesson1.polymorphism;

public class Vehicle {
  public String Brand;

  public Vehicle(String brand) {
    Brand = brand;
  }

  public String getBrand() {
    return Brand;
  }

  public void setBrand(String brand) {
    Brand = brand;
  }

  public void start(){
    System.out.println("Vehicle starting");
  }
}
