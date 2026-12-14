package lesson_4.task_1;

public class Dog extends Animal {
    private static int dogCount;

    public Dog(String name) {
        super(name);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }

    @Override
    public void run(int runDistance) {
        if (runDistance <= 500 && runDistance > 0) {
            super.run(runDistance);
        } else if (runDistance > 500) {
            System.out.println(getName() + ": преодолено 500 м, время отдохнуть");
        } else {
            System.out.println("Некорректное значение");
        }
    }

    @Override
    public void swim(int swimDistance) {
        if (swimDistance <= 10 && swimDistance > 0) {
            super.swim(swimDistance);
        } else if (swimDistance > 10) {
            System.out.println(getName() + ": преодолено 10 м, время отдохнуть");
        } else {
            System.out.println("Некорректное значение");
        }
    }
}
