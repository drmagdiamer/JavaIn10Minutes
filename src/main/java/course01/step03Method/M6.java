package course01.step03Method;

import java.util.Scanner;

public class M6 {
  public static void main(String[] args) {
    float[] data = new float[3];
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter first data ");
    data[0] = scanner.nextFloat();
    System.out.print("Enter 2nd data ");
    data[1] = scanner.nextFloat();
    System.out.print("Enter 3rd data ");
    data[2] = scanner.nextFloat();

    System.out.println("Demonstrating some raises");
    System.out.println("First element " + data[0]);
    System.out.println("Second element " + data[1]);
    System.out.println("Third element " + data[2]);
    System.out.println("Array length: " + data.length);

    System.out.println("___________________________");
    double result = 0;
    for (int i = 0; i < data.length; i++) {
      result = predictRaise(data[i]);
      System.out.println("With raise, salary is " + String.format("%.2f", result));
    }
  }

  public static double predictRaise(double moneyAmount) {
    double newAmount;
    final double RAISE = 1.10;
    newAmount = moneyAmount * RAISE;
    return newAmount;
  }
}
