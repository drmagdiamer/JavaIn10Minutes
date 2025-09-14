package course01.step01FlowControl;

import java.util.Scanner;

public class Main13 {
  public static void main(String[] args) {
    int height, width;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the height: ");
    height = scanner.nextInt();

    System.out.print("Enter the width: ");
    width = scanner.nextInt();

    for (int i = 1; i <= height; i++) {
      for (int j = 1; j <= width; j++) {
        if (i == 1 || i == height || j == 1 || j == width) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }

    scanner.close();
  }
}
