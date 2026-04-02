package Middle;

import java.util.Scanner;

public class FirstTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FirstTask calculator = new FirstTask();

        System.out.println("Выберете действие: ");
        System.out.println("+ или - или / или *");
        String action = scanner.next();

        if (action.equals("+")) {
            calculator.addition(scanner);
        } else if (action.equals("-")) {
            calculator.subtraction(scanner);
        } else if (action.equals("*")) {
            calculator.multiplication(scanner);
        } else if (action.equals("/")) {
            calculator.division(scanner);
        }

    }

    public void addition(Scanner scanner) {
        System.out.println("Введите первый аргумент: ");
        int a = scanner.nextInt();

        System.out.println("Введите второй аргумент: ");
        int b = scanner.nextInt();

        System.out.println("Результат: " + (a + b));
    }

    public void subtraction(Scanner scanner) {
        System.out.println("Введите первый аргумент: ");
        int a = scanner.nextInt();

        System.out.println("Введите второй аргумент: ");
        int b = scanner.nextInt();

        System.out.println("Результат: " + (a - b));
    }

    public void multiplication(Scanner scanner) {
        System.out.println("Введите первый аргумент: ");
        int a = scanner.nextInt();

        System.out.println("Введите второй аргумент: ");
        int b = scanner.nextInt();

        System.out.println("Результат: " + (a * b));
    }

    public void division(Scanner scanner) {
        System.out.println("Введите первый аргумент: ");
        int a = scanner.nextInt();

        System.out.println("Введите второй аргумент: ");
        int b = scanner.nextInt();

        System.out.println("Результат: " + (a / b));
    }
}
