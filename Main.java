import java.util.Arrays;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String line = sc.nextLine();

    if (line.length() == 0) {
      System.out.println("none");
    }

    int[] nums = Arrays.stream(line.split(" ")).mapToInt(Integer::parseInt).toArray();
    long total = 0;
    for (int num : nums) {
      total += num;
    }

    float average = (float) total / nums.length;

    StringBuilder sb = new StringBuilder();
    for (int num : nums) {
      if (num > average) {
        if (sb.length() > 0) {
          sb.append(" ");
        }
        sb.append(num);
      }
    }

    String output = sb.toString();
    if (output != "") {
      System.out.println(output);
    } else {
      System.out.println("none");
    }
  }
}
