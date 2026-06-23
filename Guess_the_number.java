import java.util.Random;
import java.util.Scanner;

public class Guess_the_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = new Random().nextInt(101);
        int count = 1;
        System.out.println("Я загадал число от 0 до 100. Попробуй угадать!");
        int a = sc.nextInt();
        while (a != number) {
            if (a > number) {
                System.out.println("Загаданное число меньше");
            } else {
                System.out.println("Загаданное число больше");
            }
            System.out.print("Введите число: ");
            a = sc.nextInt();
            count++;
        }
        System.out.println("Поздравляю! Вы угадали число " +
                number + " за " + count + " попыток!");
    }
}
