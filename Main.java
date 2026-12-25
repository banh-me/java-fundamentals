import java.util.Scanner;

public class Main {
  static String evaluate(String line) {
    String[] inputs = line.split("/");

    if (inputs.length != 2) {
      return "bad format";
    }

    try {
      int a = Integer.parseInt(inputs[0]);
      int b = Integer.parseInt(inputs[1]);
      return String.valueOf(a / b);
    } catch (NumberFormatException e) {
      return "bad number";
    } catch (ArithmeticException e) {
      return "divide by zero";
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine().trim());

    for (int i = 0; i < n; i++) {
      System.out.println(evaluate(sc.nextLine()));
    }
  }
}
