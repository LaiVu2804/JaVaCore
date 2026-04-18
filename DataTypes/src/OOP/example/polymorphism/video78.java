package OOP.example.polymorphism;

public class video78 {

  public static void main(String[] args) {

    Car car = new Car("Ford");
    Motorbike motor = new Motorbike("bwm");
    Bus bus = new Bus("vin");

    Vehicle[] phuongTien = {car, motor, bus};

    for (Vehicle v : phuongTien) {
      v.start();
    }
  }

}
