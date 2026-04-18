package lesson1.Interface;

public class Pizza implements FoodItem {

  String sauce;
  String fries;

  public Pizza(String fries, String sauce) {
    this.fries = fries;
    this.sauce = sauce;
  }

  public String getSauce() {
    return sauce;
  }

  public void setSauce(String sauce) {
    this.sauce = sauce;
  }

  public String getFries() {
    return fries;
  }

  public void setFries(String fries) {
    this.fries = fries;
  }

  @Override
  public void getName() {
    System.out.println("Name Fries: " + fries);
  }

  @Override
  public void getPrice() {
    System.out.println("Quantity sauce: " + sauce);
  }

}
