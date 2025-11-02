import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число для таблицы умножения: ");
        int number = scanner.nextInt();

        // Проверка условий
        if (number < 0) {
            System.out.println("Ошибка: программа не выводит таблицу для отрицательных чисел.");
        } else if (number >= 100) {
            System.out.println("Ошибка: программа не выводит таблицу для чисел 100 и более.");
        } else if (number == 0) {
            System.out.println("Умножение на 0 для всех случаев дает 0.");
        } else {
            // Выводим таблицу умножения для корректных чисел
            System.out.println("Таблица умножения для числа " + number + ":");
            System.out.println();

            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " × " + i + " = " + (number * i));
            }
        }

        scanner.close();
    }
}