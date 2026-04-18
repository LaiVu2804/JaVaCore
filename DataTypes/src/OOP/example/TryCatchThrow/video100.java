package OOP.example.TryCatchThrow;

import java.util.Scanner;

public class video100 {

  public static void checkScore(int score) throws IllegalArgumentException {
    if (score < 0 || score > 10) {
      throw new IllegalArgumentException("Diem cua ban khong hop le ! Nhap lai");
    }
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap vao diem cua ban: ");
    int score = sc.nextInt();

    try {
      checkScore(score); // gọi hàm có thể throw exception
      System.out.println("Diem cua ban la: " + score);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    } finally {
      System.out.println("Ket thuc chuong trinh!");
    }
    sc.close();
  }
}

