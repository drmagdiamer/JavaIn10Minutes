package course01.step01FlowControl;

import java.util.Scanner;

public class Main11 {
  public static void main(String[] args) {
    int start;
    int end;
    Scanner scanner = new Scanner(System.in);
    System.out.print("Please enter start number: ");
    start = scanner.nextInt();
    System.out.print("Please enter end number: ");
    end = scanner.nextInt();
    if (end < start) {
      System.out.println("End number should be greater than start number");
    } else {
      System.out.print("The sum of the number between " + start + " and " + end + " is: ");
      int sum = 0;
      for (int i = start; i <= end; i++) {
        sum = sum + i;
      }
      System.out.println(sum);
    }
    scanner.close();
  }
}
