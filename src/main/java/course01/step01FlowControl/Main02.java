package course01.step01FlowControl;

import java.util.Scanner;

public class Main02 {
  public static void main(String[] args) {
    int number;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter an integer: ");
    number = scanner.nextInt();
    System.out.println("You entered: " + number);
    scanner.close();
  }
}
