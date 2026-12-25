import java.util.Scanner;

interface Formatter {
  String format(String s);

  default Formatter andThen(Formatter next) {
    return s -> next.format(format(s));
  }
}

class Shout implements Formatter {
  @Override
  public String format(String s) {
    return s.toUpperCase() + "!";
  }
}

class Whisper implements Formatter {
  @Override
  public String format(String s) {
    return s.toLowerCase();
  }
}

class Reverse implements Formatter {
  @Override
  public String format(String s) {
    return new StringBuilder(s).reverse().toString();
  }
}

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String line = sc.nextLine();
    int count = Integer.parseInt(sc.nextLine().trim());

    Formatter formatter = s -> s;
    for (int i = 0; i < count; i++) {
      String rule = sc.nextLine().trim();
      Formatter next =
          switch (rule) {
            case "shout" -> new Shout();
            case "whisper" -> new Whisper();
            case "reverse" -> new Reverse();
            default -> s -> s;
          };

      formatter = formatter.andThen(next);
    }

    System.out.println(formatter.format(line));
  }
}
