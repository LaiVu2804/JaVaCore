package lesson1.polymorphism;

public class daHinh {

  public static void main(String[] args) {
    Car car = new Car("bmw");
    Bus bus = new Bus("Lien doanh");
    Motorbike motor = new Motorbike("z100");

    Vehicle [] vehicle = {car,bus,motor};

    for (Vehicle vu : vehicle) {
      vu.start();
    }
  }

}
