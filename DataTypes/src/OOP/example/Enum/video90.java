package OOP.example.Enum;

import java.util.Scanner;

public class video90 {

  public static void main(String[] args) {

    do {
      Scanner sc = new Scanner(System.in);
      System.out.print("Nhập trạng thái đơn hàng: ");
      String status = sc.nextLine().toUpperCase();

      try {
        OrderStatus input = OrderStatus.valueOf(status);
        //Chuyển một chuỗi (String) thành giá trị enum tương ứng
        //Java sẽ tìm trong enum OrderStatus một hằng có tên giống status
        //Nếu tìm thấy → trả về giá trị enum
        //Nếu không → ném lỗi (IllegalArgumentException)

        System.out.println("Nhập trạng thái đơn hàng: " + input.getDescription());
        System.out.println("Trạng thái: " + input.hasFinal());
      } catch (Exception e) {
        System.out.println("Trạng thái không hợp lệ!");
      }
    }
    while (true);
  }

}
