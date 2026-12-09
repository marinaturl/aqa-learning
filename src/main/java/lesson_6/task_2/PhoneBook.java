package lesson_6.task_2;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class PhoneBook {
    private final Map<String, Set<String>> phoneBook = new TreeMap<>();

    public void add(String name, String number) {
        phoneBook.computeIfAbsent(name, k -> new HashSet<>()).add(number);
    }

    public Set<String> get(String name) {
        return phoneBook.get(name);
    }
}
