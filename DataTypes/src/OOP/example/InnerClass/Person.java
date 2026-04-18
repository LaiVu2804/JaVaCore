package OOP.example.InnerClass;

public class Person {

  private String name;

  public Person(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  static class IDCard {

    private String soID;
    private String cccd;

    public IDCard(String cccd, String soID) {
      this.cccd = cccd;
      this.soID = soID;
    }

    public String getSoID() {
      return soID;
    }

//    public void printInfo() {
//      System.out.println("Ten cua ban: " + getName());
//    }

    public void setSoID(String soID) {
      this.soID = soID;
    }

    public String getCccd() {
      return cccd;
    }

    public void setCccd(String cccd) {
      this.cccd = cccd;
    }
  }
}
