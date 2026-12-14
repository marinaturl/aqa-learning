package lesson_4.task_1;

public class Animal {
    private String name;
    private static int animalCount;

    public Animal(String name) {
        this.name = name;
        animalCount++;
    }

    public String getName() {
        return name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    public void run(int runDistance) {
        System.out.println(getName() + " пробежал " + runDistance + " м.");
    }

    public void swim(int swimDistance) {
        System.out.println(getName() + " проплыл " + swimDistance + " м.");
    }
}
