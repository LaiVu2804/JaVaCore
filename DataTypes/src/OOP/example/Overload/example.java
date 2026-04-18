package OOP.example.Overload;

public class example {

  public static String print(String name) {
    return name;
  }

  public static String print(String name, int age) {
    return name + age;
  }

  public static String print(String name, int age, String city) {
    return name + age + city;
  }

  public static void main(String[] args) {

    System.out.println("Name: " + print("LaiHoangVu"));
    System.out.println("Age: " + print("LaiHoangVu", 24));
    System.out.println("Name: " + print("LaiHoangVu", 24, "HaNoi"));

  }
}
