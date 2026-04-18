package OOP.example;

public class Product {

  String name;
  double price;

  public Product(String name, double price) {
    this.name = name;
    this.price = price;
  }

  void disPlay() {
    System.out.println("sp: " + name + "-->Price = " + price);
  }
}
