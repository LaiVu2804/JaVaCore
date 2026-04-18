import java.util.Scanner;

public class CacKieuDuLieu {

  public static void main(String[] args) {

    System.out.println("Hello World");

    //Char chi 1 ky tu
    char vu1 = 'l';
    String vu = "laihoangvu";
    int[] total = {80, 801, 900};
    System.out.println("Điểm: " + total[0] + ", " + total[1] + ", " + total[2]);

    //Chuyen doi du lieu sang kieu khac
    String abc = "123.5";
    double abc1 = Double.valueOf(abc);
    System.out.println("abc1 = " + abc1);

    //Tinh toan
    double a = 10.4, b = 20.3;
    float c = (float) ((float) a + b);
    System.out.printf("c = %.3f", c);

    //So sanh
    int a1 = 10, b1 = 11;
    boolean c1 = a1 < b1;
    System.out.println("c1 = " + c1);

    //Toan tu phu dinh
    boolean c2 = true;
    System.out.println("c2 = " + (!c2));

    //Scanner
//    float a3;
//    System.out.print("a3 = ");
//    Scanner sc = new Scanner(System.in);
//    a3 = sc.nextFloat();
//    System.out.println("Tuoi = " +a3);

    //BTVN
//    String HoTen;
//    int tuoi;
//    System.out.print("Nhap vao ho ten: ");
//    Scanner sc2 = new Scanner(System.in);
//    HoTen = sc2.nextLine();
//
//    System.out.print("Nhap vao tuoi: ");
//    Scanner sc3 = new Scanner(System.in);
//    tuoi = sc3.nextInt();
//
//    System.out.println("HoTen = " + HoTen);
//    System.out.println("Tuoi = " + tuoi);

    //Tinh hcn
    float d, r, cv, min;
    System.out.print("Nhap chieu dai: ");
    Scanner sc4 = new Scanner(System.in);
    d = sc4.nextFloat();

    System.out.print("Nhap chieu rong: ");
    Scanner sc5 = new Scanner(System.in);
    r = sc5.nextFloat();

    cv = (d + r) * 2;
    System.out.println("Cv = " + cv);

    min = Math.min(d, r);
    System.out.println("Canh nho nhat la: " + min);
  }
}
