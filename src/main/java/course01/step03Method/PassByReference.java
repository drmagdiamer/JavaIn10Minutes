package course01.step03Method;

public class PassByReference {
  public static void main(String[] args) {
    double[] data = {200.00, 800.00, 400.00};

    predictRaise(data);

    System.out.println("___________________________");
    for (double amount : data) {
      System.out.println("After raise, salary is " + String.format("%.2f", amount));
    }
  }

  public static void predictRaise(double[] moneyAmount) {
    final double RAISE = 1.10;
    for (int i = 0; i < moneyAmount.length; i++) {
      moneyAmount[i] = moneyAmount[i] * RAISE;
      System.out.println("With raise, salary is " + String.format("%.2f", moneyAmount[i]));
    }
  }
}
