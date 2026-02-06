package ex5;

import java.util.Scanner;

class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double sub(double a, double b) {
        return a - b;
    }

    public double mul(double a, double b) {
        return a * b;
    }

    public double div(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Поділ на нуль неможливий!");
        }
        return a / b;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        try {
            System.out.print("Введіть перше число: ");
            double num1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Введіть друге число: ");
            double num2 = Double.parseDouble(scanner.nextLine());

            System.out.print("Введіть операцію (+, -, *, /): ");
            String op = scanner.nextLine();

            double result;

            switch (op) {
                case "+":
                    result = calc.add(num1, num2);
                    break;
                case "-":
                    result = calc.sub(num1, num2);
                    break;
                case "*":
                    result = calc.mul(num1, num2);
                    break;
                case "/":
                    result = calc.div(num1, num2);
                    break;
                default:
                    throw new IllegalArgumentException("Невідома операція!");
            }

            System.out.println("Результат: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: введено не число!");
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}

