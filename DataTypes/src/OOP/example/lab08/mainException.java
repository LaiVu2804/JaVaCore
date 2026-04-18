package OOP.example.lab08;

import java.util.Scanner;

public class mainException {

  public static void main(String[] args) {

    try (Scanner scanner = new Scanner(System.in);) {

      System.out.println("username: ");
      String username = scanner.nextLine();

      System.out.println("password: ");
      String password = scanner.nextLine();
      if (password.length() < 6) {
        throw new IllegalArgumentException("Mật khẩu phải >= 6 ký tự!");
      } else {
        System.out.println("số dư ban đầu: ");
        double balance = scanner.nextDouble();

        System.out.println("số tiền cần rút: ");
        double amount = scanner.nextDouble();

        BankAccount account = new BankAccount(username, password, balance);
        account.withdraw(amount);
      }
    } catch (Exception e) {
      System.out.println(e.getClass().getName() + ": " + e.getMessage());
    } finally {
      System.out.println("Thank you for using this program.");
    }
  }
}
