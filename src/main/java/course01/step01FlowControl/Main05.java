package course01.step01FlowControl;

import java.util.Scanner;

public class Main05 {
  public static void main(String[] args) {
    int age;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Please enter your age as an integer : ");
    age = scanner.nextInt();
    System.out.println("You are " + age + " years old.");
    if (age < 18) {
      System.out.println("You cannot drive");
      System.out.println("You are a minor");
    } else {
      System.out.println("You can drive");
      System.out.println("You are an adult");
    }
    scanner.close();
    System.out.println("Goodbye!");
  }
}
