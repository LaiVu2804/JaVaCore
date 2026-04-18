package OOP.example.Collection.Lab09;

public class Member implements Comparable<Member> {

  private String name;
  private String id;
  private int age;

  public Member(String name, String id, int age) {
    this.name = name;
    this.id = id;
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  @Override
  public String toString() {
    return "Member{" +
        "name='" + name + '\'' +
        ", id='" + id + '\'' +
        ", age=" + age +
        '}';
  }

  @Override
  public int compareTo(Member o) {
//    if (this.age != o.getAge()) {
//      return this.age - o.getAge();
//    } else {
//      return this.name.compareTo(o.getName());
//    }
    return this.name.compareTo(o.getName());
  }
}

