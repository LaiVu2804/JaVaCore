import java.util.Scanner;

public class AllinOne {

  public static void main(String[] args) {

    float diemTB, toan, van, anh;

    do {
      System.out.println();
      System.out.println("-------------------------- Menu chinh ----------------------------");
      System.out.println("1.Tinh diem trung binh");
      System.out.println("2.Danh gia hoc luc");
      System.out.println("3.Ket thuc chuong trinh");
      System.out.println("-------------------------- Menu chinh ----------------------------");
      System.out.print("Nhap vao lua chon cua ban: ");
      int t = new Scanner(System.in).nextInt();

      switch (t) {
        case 1:
          System.out.print("Diem toan: ");
          toan = new Scanner(System.in).nextFloat();

          System.out.print("Diem van: ");
          van = new Scanner(System.in).nextFloat();

          System.out.print("Diem anh: ");
          anh = new Scanner(System.in).nextFloat();

          if ((toan + van + anh) > 0) {
            diemTB = (toan + van + anh) / 3;
            System.out.println("Diem tb la: " + diemTB);
          } else {
            System.out.println("Diem khong thoa man. Nhap lai: ");
          }
        case 2:
          System.out.println("Nhap diem trung binh: ");
          diemTB = new Scanner(System.in).nextFloat();

          if (diemTB > 8) {
            System.out.println("Hoc sinh gioi !");
          } else if (diemTB <= 8 && diemTB >= 6.5) {
            System.out.println("Hoc sinh kha !");
          } else if (diemTB <= 6.5) {
            System.out.println("Hoc sinh tb !");
          }

        case 3:
          char xacnhan;
          System.out.println("Ban co chac chan muon thoat ?");
          xacnhan = new Scanner(System.in).next().charAt(0);
          if (xacnhan == '1') {
            System.out.println("cam on ban da su dung ct !");
            return;
          } else {
            xacnhan = 0;
          }
          break;
        default:
          System.out.println("Xin moi chon lai lua chon !");
      }
    }
    while (true);
  }
}


