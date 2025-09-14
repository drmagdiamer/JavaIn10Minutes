package course01.step03Method;

import java.util.Scanner;

public class M7 {
  public static void main(String[] args) {
    float[] data = new float[3];
    Scanner scanner = new Scanner(System.in);
    for (int i = 0; i < data.length; i++) {
      System.out.print("Enter data " + (i + 1) + ": ");
      data[i] = scanner.nextFloat();
    }

    System.out.println("Demonstrating some raises");
    System.out.println("First element " + data[0]);
    System.out.println("Second element " + data[1]);
    System.out.println("Third element " + data[2]);
    System.out.println("Array length: " + data.length);

    System.out.println("___________________________");
    double result = 0;
    for (float salary : data) {
      result = predictRaise(salary);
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
