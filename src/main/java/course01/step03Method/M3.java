package course01.step03Method;

public class M3 {
  public static void main(String[] args) {
    double mySalary = 200.00;
    double aSalary = 800.00;
    System.out.println("Demonstrating some raises");
    predictRaise(400.00);
    predictRaise(mySalary);
    predictRaise(aSalary);
  }

  public static void predictRaise(double moneyAmount) {
    double newAmount;
    final double RAISE = 1.10;
    newAmount = moneyAmount * RAISE;
    System.out.println("With raise, salary is " + String.format("%.2f", newAmount));
  }
}
