package OOP.example.polymorphism;

public class Car extends Vehicle {

  public Car(String brand) {
    super(brand);
  }

  @Override
  public void start() {
    System.out.println("Car " + super.brand + " is starting with key...");
  }
}
