package lesson1.polymorphism;

public class Bus extends Vehicle {

  public Bus(String brand) {
    super(brand);
  }

  @Override
  public void start() {
    System.out.println("Bus " + super.Brand + " is starting with air brakes...");
  }

}
