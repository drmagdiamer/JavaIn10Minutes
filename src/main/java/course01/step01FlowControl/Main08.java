package course01.step01FlowControl;

import java.util.Scanner;

public class Main08 {
  public static void main(String[] args) {
    int accountMoney, withdraw;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Please enter the money in your account ");
    accountMoney = scanner.nextInt();

    System.out.print("Please enter the withdraw amount ");
    withdraw = scanner.nextInt();

    if (accountMoney < withdraw) {
      System.out.println("ERROR: Insufficient balance");
    } else {
      if ((withdraw % 50) == 0) {
        System.out.println("Transaction successful");
        System.out.println("Remaining balance: " + (accountMoney - withdraw));
      } else {
        System.out.println("ERROR: Please enter the amount in multiples of 50");
      }
    }
  }
}
