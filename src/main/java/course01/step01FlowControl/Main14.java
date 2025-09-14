package course01.step01FlowControl;

import java.util.Scanner;

public class Main14 {
  public static void main(String[] args) {
    int length;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the length of the square: ");
    length = scanner.nextInt();

    for (int i = 1; i <= length; i++) {
      for (int j = 1; j <= length; j++) {
        if (i == j || i + j == length + 1) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }
}
