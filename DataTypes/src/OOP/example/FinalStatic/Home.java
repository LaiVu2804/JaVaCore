package OOP.example.FinalStatic;

public class Home {

  public static void main(String[] args) {
    Residential r = new Residential();
    //r.name = "vu"; vi da khai bao final nen khong dc thay doi gia tri
    System.out.println(r.name);

    //Test static
    Residential.testStatic(); //Goi bang thuoc tinh trong chinh class cua no
  }

}
