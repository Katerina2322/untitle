package for_while;

import java.util.Scanner;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите положительное число: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Ошибка: число должно быть больше 0.");
        } else {
            System.out.print("Простые числа: ");
            boolean firstPrime = true;

            for (int i = 2; i <= number; i++) {
                if (isPrime(i)) {
                    if (!firstPrime) {
                        System.out.print(", ");
                    }
                    System.out.print(i);
                    firstPrime = false;
                }
            }
            System.out.println();

            long factorial = calculateFactorial(number);
            System.out.println("Факториал числа " + number + " = " + factorial);
        }

        scanner.close();
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static long calculateFactorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}