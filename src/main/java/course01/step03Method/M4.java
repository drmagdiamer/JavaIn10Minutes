package course01.step03Method;

public class M4 {
  public static void main(String[] args) {
    double[] data = {200.00, 800.00, 400.00};

    System.out.println("Demonstrating some raises");
    System.out.println("First element " + data[0]);
    System.out.println("Second element " + data[1]);
    System.out.println("Third element " + data[2]);
    System.out.println("Array length: " + data.length);

    System.out.println("___________________________");
    for (int i = 0; i < data.length; i++) {
      predictRaise(data[i]);
    }

    System.out.println("___________________________");
    for (double amount : data) {
      predictRaise(amount);
    }
  }

  public static void predictRaise(double moneyAmount) {
    double newAmount;
    final double RAISE = 1.10;
    newAmount = moneyAmount * RAISE;
    System.out.println("With raise, salary is " + String.format("%.2f", newAmount));
  }
}
