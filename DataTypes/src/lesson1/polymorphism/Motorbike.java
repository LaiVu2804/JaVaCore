package lesson1.polymorphism;

public class Motorbike extends Vehicle{

  public Motorbike(String brand) {
    super(brand);
  }

  @Override
  public void start() {
    System.out.println("Motorbike "+super.Brand+" is kick-starting...");
  }
}
