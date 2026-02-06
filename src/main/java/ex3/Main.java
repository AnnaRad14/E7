package ex3;

import java.util.Arrays;
import java.util.Scanner;

class Price implements Comparable<Price> {
    private String productName;
    private String storeName;
    private double price; // в гривнях

    public Price(String productName, String storeName, double price) {
        this.productName = productName;
        this.storeName = storeName;
        this.price = price;
    }

    public String getStoreName() {
        return storeName;
    }

    @Override
    public String toString() {
        return productName + " – " + storeName + " (ціна: " + price + " грн)";
    }

    @Override
    public int compareTo(Price other) {
        return this.storeName.compareToIgnoreCase(other.storeName);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Price[] products = new Price[2];

        for (int i = 0; i < products.length; i++) {
            System.out.println("Введіть дані товару #" + (i + 1));

            System.out.print("Назва товару: ");
            String productName = scanner.nextLine();

            System.out.print("Назва магазину: ");
            String storeName = scanner.nextLine();

            System.out.print("Ціна у гривнях: ");
            double price = Double.parseDouble(scanner.nextLine());

            products[i] = new Price(productName, storeName, price);
        }

        Arrays.sort(products);

        System.out.print("Введіть назву магазину для пошуку: ");
        String searchStore = scanner.nextLine();

        boolean found = false;
        for (Price p : products) {
            if (p.getStoreName().equalsIgnoreCase(searchStore)) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Помилка: такого магазину немає!");
        }
    }
}

