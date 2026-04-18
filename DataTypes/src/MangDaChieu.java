import java.util.Scanner;

public class MangDaChieu {

  public static void main(String[] args) {
//    int[][] vu = {{1, 2, 3}, {4, 5, 6}};
//
//    for (int i = 0; i < vu.length; i++) {
//      for (int j = 0; j < vu[i].length; j++) {
//        System.out.print(vu[i][j] + " ");
//      }
//      System.out.println();
//    }
//
//    //Foreach
//    double sum = 0;
//    double dtb = 0;
//    double[] diem = {8.5, 7.0, 9.0, 6.5, 8.0};
//    for (double d : diem) {
//      sum += d;
//      dtb = sum / diem.length;
//    }
//    System.out.println("tong = " + sum);
//    System.out.println("dtb = " + dtb);

    //BTVN
//    String[] names = new String[5];
//    double[] scores = new double[5];
//
//    for (int i = 1; i <= 3; i++) {
//      System.out.println("Nhap vao ten sv " + i + ": ");
//      String name = new Scanner(System.in).next();
//      names[i - 1] = name;
//
//      System.out.println("Nhap vao diem cua sv " + i + ": ");
//      double score = new Scanner(System.in).nextDouble();
//      scores[i - 1] = score;
//    }
//
//    double dtb1 = 0;
//    double sum1 = 0;
//    System.out.println("Danh sach sinh vien: ");
//    for (int i = 1; i <= 3; i++) {
//      System.out.println("Ten sv " + i + ": " + names[i - 1] + "," + " diem la: " + scores[i - 1]);
//      sum1 += scores[i - 1];
//      dtb1 = sum1 / 3;
//    }
//    System.out.println("Diem tb la: " + dtb1);
//
//    double max = 0;
//    for (int i = 1; i <= 3; i++) {
//      if (scores[i - 1] > max) {
//        max = scores[i - 1];
//      }
//    }
//    System.out.println("sv co diem cao nhat la:  " + max);

    //BTVN
    Scanner sc = new Scanner(System.in);

    System.out.print("Nhap so san pham cua mang: ");
    int n = sc.nextInt();
    sc.nextLine();

    String[] name = new String[n];
    Double[] price = new Double[n];
    double tong = 0;

    for (int i = 1; i <= n; i++) {
      System.out.print("Nhap ten sp [" + i + "]: ");
      String sp = new Scanner(System.in).nextLine();
      name[i - 1] = sp;

      System.out.print("Nhap so tien san pham: ");
      double sprices = new Scanner(System.in).nextDouble();
      price[i - 1] = sprices;
    }

    for (int i = 1; i <= n; i++) {
      System.out.println("cac san pham vua nhap: " + name[i - 1] + ", gia: " + price[i - 1]);
      tong += price[i - 1];
    }

    System.out.println("Gia tong: " + tong);

    sc.close();

  }
}
