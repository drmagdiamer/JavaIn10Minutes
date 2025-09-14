package course01.step01FlowControl;

import java.util.Scanner;

public class Main04 {
  public static void main(String[] args) {
    String name;
    int age;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Please enter your name: ");
    name = scanner.nextLine();
    System.out.print("Please enter your age as an integer : ");
    age = scanner.nextInt();
    System.out.println("Hello " + name);
    System.out.println("You are " + age + " years old.");
    scanner.close();
  }
}
