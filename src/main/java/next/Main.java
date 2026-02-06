package next;

import java.util.Arrays;
import java.util.Scanner;

class Worker implements Comparable<Worker> {
    private String fullName;
    private String position;
    private int startYear;

    public Worker(String fullName, String position, int startYear) {
        this.fullName = fullName;
        this.position = position;
        this.startYear = startYear;
    }

    public String getFullName() {
        return fullName;
    }

    public int getStartYear() {
        return startYear;
    }

    @Override
    public String toString() {
        return fullName + " – " + position + " (рік надходження: " + startYear + ")";
    }

    @Override
    public int compareTo(Worker other) {
        return this.fullName.compareToIgnoreCase(other.fullName);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Worker[] workers = new Worker[5];

        for (int i = 0; i < workers.length; i++) {
            System.out.println("Введіть дані працівника #" + (i + 1));

            System.out.print("Прізвище та ініціали: ");
            String name = scanner.nextLine();

            System.out.print("Посада: ");
            String position = scanner.nextLine();

            System.out.print("Рік надходження на роботу: ");
            int year;
            try {
                year = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: рік введено не у правильному форматі!");
                i--;
                continue;
            }

            workers[i] = new Worker(name, position, year);
        }

        Arrays.sort(workers);

        System.out.print("Введіть мінімальний стаж роботи для відбору працівників: ");
        int minExperience = scanner.nextInt();
        int currentYear = java.time.Year.now().getValue();

        System.out.println("Працівники зі стажем більше " + minExperience + " років:");
        for (Worker w : workers) {
            int experience = currentYear - w.getStartYear();
            if (experience > minExperience) {
                System.out.println(w.getFullName() + " (стаж: " + experience + " років)");
            }
        }
    }
}
