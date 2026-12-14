package lesson_3;

import java.time.LocalDate;

public class Product {

    private String name;
    private LocalDate productionDate;
    private String manufacturer;
    private String countryOfOrigin;
    private double price;
    private boolean isReserved;

    public Product(String name, LocalDate productionDate, String manufacturer, String countryOfOrigin, double price, boolean isReserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReserved = isReserved;
    }

    public void printProductInfo() {
        System.out.println("Название: " + name +
                "; дата производства: " + productionDate +
                "; производитель: " + manufacturer +
                "; страна происхождения: " + countryOfOrigin +
                "; цена: " + price + "; " +
                (isReserved ? "забронирован" : "доступен для брони"));
    }
}
