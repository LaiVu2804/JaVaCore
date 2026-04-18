package lesson1.Interface;

public class Drink implements FoodItem {

  String name;
  String price;

  public Drink(String name, String price) {
    this.name = name;
    this.price = price;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setPrice(String price) {
    this.price = price;
  }

  @Override
  public void getName() {
    System.out.println("Dring " + name);
  }

  @Override
  public void getPrice() {
    System.out.println("Price drink: " + price);
  }

}
