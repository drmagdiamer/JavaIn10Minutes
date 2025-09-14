package course01.step03Method;

import java.util.ArrayList;
import java.util.Scanner;

public class M8 {
  public static void main(String[] args) {
    ArrayList<Float> data = new ArrayList();
    Scanner scanner = new Scanner(System.in);

    float value = 0f;
    for (int i = 0; ; i++) {
      System.out.print("Enter data " + (i + 1) + ": ");
      value = scanner.nextFloat();
      if (value <= 0) {
        break;
      }
      data.add(value);
    }

    System.out.println("___________________________");
    double result = 0;
    for (float salary : data) {
      result = predictRaise(salary);
      System.out.println("With raise, salary is " + String.format("%.2f", result));
    }

    System.out.println("___________________________");

    for (int i = 0; i < data.size(); i++) {
      result = predictRaise(data.get(i));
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
