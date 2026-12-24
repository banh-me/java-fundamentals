import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String lines = sc.nextLine();
    String[] words = lines.split(" ");
    Map<String, Integer> count = new HashMap<>();

    for (String word : words) {
      count.put(word, count.getOrDefault(word, 0) + 1);
    }

    int max = Integer.MIN_VALUE;
    String mostFrequentWord = null;
    for (String word : words) {
      if (count.get(word) > max) {
        mostFrequentWord = word;
        max = count.get(word);
      }
    }

    if (mostFrequentWord != null) {
      System.out.println(mostFrequentWord + " " + max);
    }
  }
}
