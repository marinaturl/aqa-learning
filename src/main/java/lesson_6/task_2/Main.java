package lesson_6.task_2;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Белов", "81123456789");
        phoneBook.add("Белов", "82223456789");
        phoneBook.add("Белов", "83323456789");
        phoneBook.add("Чернов", "84567856789");
        phoneBook.add("Краснов", "85678956789");

        System.out.println(phoneBook.get("Белов"));
    }
}
