package lesson1.Interface;

public class mainInterface {

  public static void main(String[] args) {
    Burger burger = new Burger("guaU","150");
    Pizza pizza = new Pizza("crack","1500");
    Drink drink = new Drink("cocacola","32.000VND");

    FoodItem[] foodItems = {burger,pizza,drink};

    for(FoodItem foodItem : foodItems){
      foodItem.getName();
      foodItem.getPrice();
    }
  }
}
