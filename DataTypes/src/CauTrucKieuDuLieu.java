import java.util.Scanner;

public class CauTrucKieuDuLieu {

  public static void main(String[] args) {

    //
//    int day;
//    System.out.print("Nhap so: ");
//    Scanner sc = new Scanner(System.in);
//    day = sc.nextInt();
//
//    String sc1 = switch (day) {
//      case 1 -> "Monday";
//      case 2 -> "Tuesday";
//      default -> "Another day";
//    };
//    System.out.println(sc1);

    //Kiem tra mat khau (cach 1)
//    String password = "laihoangvu";
//    Scanner sc2 = new Scanner(System.in);
//    String input = " ";
//    int dem = 0;
//
//    do {
//      System.out.println("Nhap mat khau cua ban: ");
//      input = sc2.nextLine();
//
//      if (!input.equals(password)) {
//        System.out.println("Sai mat khau, vui long nhap lai!");
//        dem++;
//
//        if (dem == 3) {
//          System.out.println("Ban da nhap sai 3 lan. Chuong trinh ket thuc!");
//          return;
//        }
//      }
//    }
//    while (!input.equals(password));
//    System.out.println("Mat khau dung ");

    //Break
    int a;
    System.out.print("Nhap so: ");
    Scanner sc = new Scanner(System.in);
    a = sc.nextInt();

    for (int i = 1; i <= a; i++) {
      if (i % 7 == 0) {
        System.out.println("So chia het cho 7: " + i);
        break;
      }
    }

    //Continue
    int b;
    System.out.print("Nhap so: ");
    Scanner sc1 = new Scanner(System.in);
    b = sc1.nextInt();

    for (int i = 1; i <= b; i++) {
      if (i % 2 != 0) {
        continue;
      }
      {
        System.out.println("So chia het cho 2: " + i);
      }
    }
  }
}
