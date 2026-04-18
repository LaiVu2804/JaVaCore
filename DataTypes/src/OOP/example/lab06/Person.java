package OOP.example.lab06;

public abstract class Person {

  String name;
  int age;

  abstract void work();


  public Person(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public void setName(String nam) {
    this.name = nam;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public void introduce() {
    System.out.println("My name is " + this.name + " || I am " + this.age + " years old.");
  }
}
