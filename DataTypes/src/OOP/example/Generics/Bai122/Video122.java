package OOP.example.Generics.Bai122;

public class Video122 {

  public static void main(String[] args) {

    MyTransaction<String, Integer, String> t1 = new MyTransaction("SN01", 10, "SUCCESS");
    MyTransaction<String, Integer, String> t2 = new MyTransaction("SN02", 100, "SUCCESS");
    MyTransaction<String, Integer, Status> t3 = new MyTransaction("SN03", 100, Status.PENDING);


    //Toi khong can quan tam <?> la gi , no chi dam bao type safety
    MyTransaction<?,?,?>[] vulai =  {t1, t2, t3};
    for (MyTransaction<?,?,?> t : vulai) {
      System.out.println(t);
    }
  }

}
