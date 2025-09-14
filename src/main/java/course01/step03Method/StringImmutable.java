package course01.step03Method;

public class StringImmutable {
  public static void main(String[] args) {
    String myName = "Magdi Amer";
    toUpperCase(myName);
    System.out.println(myName);
  }

  public static void toUpperCase(String name) {
    String result = name.toUpperCase();
    System.out.println(result);
  }
}
