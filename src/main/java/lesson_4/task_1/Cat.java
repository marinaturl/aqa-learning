package lesson_4.task_1;

public class Cat extends Animal {
    private static int catCount;
    private boolean isFull;

    public Cat(String name) {
        super(name);
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isFull() {
        return isFull;
    }

    @Override
    public void run(int runDistance) {
        if (runDistance <= 200 && runDistance > 0) {
            super.run(runDistance);
        } else if (runDistance > 200) {
            System.out.println(getName() + ": преодолено 200 м, время отдохнуть");
        } else {
            System.out.println("Некорректное значение");
        }
    }

    @Override
    public void swim(int swimDistance) {
        System.out.println(getName() + ": не умею плавать");
    }

    public void eat(Bowl bowl, int food) {
        if (!isFull) {
            if (bowl.getAmountOfFood() >= food && food > 0) {
                if (bowl.removeFood(food)) {
                    isFull = true;
                }
            } else if (food <= 0) {
                System.out.println("Некорректное значение");
            } else {
                System.out.println(getName() + ": этого слишком мало, не буду есть, добавь еще");
            }
        } else {
            System.out.println(getName() + ": не хочу кушать");
        }
    }
}
