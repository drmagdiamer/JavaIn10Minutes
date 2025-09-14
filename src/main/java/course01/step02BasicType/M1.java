package course01.step02BasicType;

public class M1 {
  public static void main(String[] args) {
    int y = 2 * 5 * 5 + 3 * 5 + 7;
    System.out.println("y = " + y);

    int x = 1;

    byte z = (byte) x; // type casting

    double payRate = 10.43;
    int tmp = (int) payRate;
    System.out.println("tmp = " + tmp);
    int payRateInt = (int) payRate; // Explicit cast from double to int

    System.out.println("Hello \n World \\ \" \' !");
  }
}
