import java.util.Scanner;

public class Сalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num1 = sc.nextDouble();
        sc.nextLine();
        String oper = sc.nextLine();
        double num2 = sc.nextDouble();
        switch (oper) {
            case "+" -> System.out.println(num1 + num2);
            case "-" -> System.out.println(num1 - num2);
            case "*" -> System.out.println(num1 * num2);
            case "/" -> System.out.println(num2 == 0 ? "не делится" : (num1 / num2));
            default -> System.out.println("хз");
        }
    }
}
