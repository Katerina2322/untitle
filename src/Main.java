import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число для таблицы умножения: ");
        int number = scanner.nextInt();

        System.out.println("Таблица умножения для числа " + number + ":");
        System.out.println();

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " × " + i + " = " + (number * i));
        }

        scanner.close();
    }
}