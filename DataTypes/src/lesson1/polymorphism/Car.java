package lesson1.polymorphism;

public class Car extends Vehicle {

  public Car(String brand) {
    super(brand);
  }

  @Override
  public void start() {
    System.out.println("Car " + super.Brand + " is starting with key...");
  }

}
