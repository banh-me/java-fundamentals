import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String lines = sc.nextLine();
    String output =
        Arrays.stream(lines.split(" "))
            .mapToInt(Integer::parseInt)
            .filter(n -> n % 2 != 0)
            .map(n -> n * n)
            .distinct()
            .sorted()
            .mapToObj(Integer::toString)
            .collect(Collectors.joining(" "));

    System.out.println(output);
  }
}
