package lesson1.Interface;

public class Burger implements FoodItem {

  String beef;
  String cheese;

  public Burger(String beef, String cheese) {
    this.beef = beef;
    this.cheese = cheese;
  }

  public String getBeef() {
    return beef;
  }

  public void setBeef(String beef) {
    this.beef = beef;
  }

  public String getCheese() {
    return cheese;
  }

  public void setCheese(String cheese) {
    this.cheese = cheese;
  }

  @Override
  public void getName() {
    System.out.println("Name beef: " + beef);
  }

  @Override
  public void getPrice() {
    System.out.println("Quantity cheese: " + cheese);
  }

}
