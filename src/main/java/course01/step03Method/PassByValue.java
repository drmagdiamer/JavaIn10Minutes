package course01.step03Method;

public class PassByValue {

  public static void main(String[] args) {
    int x = 4;
    int y = 5;
    System.out.println("x=" + x);
    System.out.println("y=" + y);
    float z = avg(x, y);
    System.out.println("z=" + z);
    System.out.println("x=" + x);
    System.out.println("y=" + y);
  }

  public static float avg(int a, int b) {
    float result = 0;
    result = (a + b) / 2.0f;
    a = a + 1;
    b = b + 1;
    System.out.println("a=" + a);
    System.out.println("b=" + b);
    return result;
  }
}
