import java.util.Arrays;
import java.util.Scanner;

public class MangVaChuoi {

  public static void main(String[] args) {
    int[] laivu = {10, 9, 4, 5, 7};
    System.out.println(laivu[1]);
    System.out.println(laivu.length);

    String[] vu = {"Laivu", "vu"};
    for (int i = 0; i < vu.length; i++) {
      System.out.println(vu[i]);
    }

    int[] listNumber = new int[5];
    for (int i = 1; i <= 5; i++) {
      System.out.println("Nhap vao phan tu " + i + ": ");
      int input = new Scanner(System.in).nextInt();
      listNumber[i - 1] = input;
    }
    int sum = 0;
    int max = 0;
    for (int j = 0; j < listNumber.length; j++) {
      if (listNumber[j] > max) {
        max = listNumber[j];
      }
      System.out.println("Phan tu j = " + listNumber[j]);
      sum = sum + listNumber[j];
    }
    System.out.println(sum);
    System.out.println(max);
  }

}
