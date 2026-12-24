import java.util.Scanner;

class Employee {
  protected String name;
  protected int base;

  Employee(String name, int base) {
    this.name = name;
    this.base = base;
  }

  int monthlyPay() {
    return base;
  }

  String describe() {
    return name + ": " + monthlyPay();
  }
}

class Manager extends Employee {
  private int team;

  Manager(String name, int base, int team) {
    super(name, base);
    this.team = team;
  }

  @Override
  int monthlyPay() {
    return super.monthlyPay() + (500 * team);
  }
}

class Intern extends Employee {
  Intern(String name, int base) {
    super(name, base);
  }

  @Override
  int monthlyPay() {
    return super.monthlyPay() / 2;
  }
}

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int count = sc.nextInt();
    int total = 0;
    for (int i = 0; i < count; i++) {
      String type = sc.next();
      String name = sc.next();
      int base = sc.nextInt();

      Employee employee =
          switch (type) {
            case "M" -> {
              int team = sc.nextInt();
              yield new Manager(name, base, team);
            }
            case "I" -> new Intern(name, base);
            default -> new Employee(name, base);
          };

      total += employee.monthlyPay();
      System.out.println(employee.describe());
    }

    System.out.println("Total: " + total);
  }
}
