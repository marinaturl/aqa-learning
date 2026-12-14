package lesson_3;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", LocalDate.of(2025, 2, 1), "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Apple iPhone 18", LocalDate.of(2026, 9, 18), "Apple Inc.", "USA", 1399.99, true);
        productsArray[2] = new Product("Google Pixel 11", LocalDate.of(2026, 8, 20), "Google LLC.", "USA", 1099.99, false);
        productsArray[3] = new Product("Xiaomi 17 Ultra", LocalDate.of(2026, 3, 15), "Xiaomi Corp.", "China", 999.99, false);
        productsArray[4] = new Product("OnePlus 15", LocalDate.of(2026, 10, 16), "OnePlus Technology", "China", 899.99, true);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printProductInfo();
        }

        System.out.println();

        //3 задание
        Park centralPark = new Park();
        Park.Attraction ferrisWheel = centralPark.new Attraction("Ferris Wheel", "11:00-23:00", 167);
        Park.Attraction whirlwind = centralPark.new Attraction("Whirlwind", "12:00-22:00", 88.5);
        ferrisWheel.printInfo();
        whirlwind.printInfo();

    }
}
