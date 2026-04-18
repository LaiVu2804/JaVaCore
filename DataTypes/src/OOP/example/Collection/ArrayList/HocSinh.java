package OOP.example.Collection.ArrayList;

public class HocSinh {
  private String name;
  private String age;

  public HocSinh(String name, String age) {
    this.name = name;
    this.age = age;
  }

  public String getAge() {
    return age;
  }

  public void setAge(String age) {
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  @Override
  public String toString() {
    return "HocSinh{" +
        "name='" + name + '\'' +
        ", age='" + age + '\'' +
        '}';
  }
}
