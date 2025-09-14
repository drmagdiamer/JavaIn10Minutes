package course01.step01FlowControl;

import java.util.Scanner;

public class Main07 {
  public static void main(String[] args) {
    int side1, side2, side3;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Please enter First side of triangle : ");
    side1 = scanner.nextInt();
    System.out.print("Please enter Second side of triangle : ");
    side2 = scanner.nextInt();
    System.out.print("Please enter Third side of triangle : ");
    side3 = scanner.nextInt();
    if ((side1 + side2 > side3) && (side2 + side3 > side1) && (side1 + side3 > side2)) {
      System.out.println("The triangle is valid.");

      if (side1 == side2 && side2 == side3) {
        System.out.println("The triangle is equilateral.");
      } else {
        if (side1 == side2 || side2 == side3 || side1 == side3) {
          System.out.println("The triangle is isosceles.");
        } else {
          System.out.println("The triangle is scalene.");
        }
      }

    } else {
      System.out.println("The triangle is not valid.");
    }

    scanner.close();
    System.out.println("Goodbye!");
  }
}
