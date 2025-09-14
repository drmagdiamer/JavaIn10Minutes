package course01.step01FlowControl;

import java.util.Scanner;

public class Main12 {
  public static void main(String[] args) {
    int hight, width;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the hight: ");
    hight = scanner.nextInt();

    System.out.print("Enter the width: ");
    width = scanner.nextInt();

    for (int i = 0; i < hight; i++) {
      for (int j = 0; j < width; j++) {
        System.out.print("*");
      }
      System.out.println();
    }

    scanner.close();
  }
}
