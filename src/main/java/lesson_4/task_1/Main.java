package lesson_4.task_1;

public class Main {

    public static void main(String[] args) {
        Animal ratRot = new Animal("Rot");
        Dog dogCharlie = new Dog("Чарли");
        Cat catLucky = new Cat("Lucky");

        dogCharlie.run(500);
        dogCharlie.run(501);
        dogCharlie.swim(10);
        dogCharlie.swim(11);
        catLucky.run(200);
        catLucky.run(201);
        catLucky.swim(5);

        System.out.println(Animal.getAnimalCount());
        System.out.println(Dog.getDogCount());
        System.out.println(Cat.getCatCount());

        Cat[] array = {new Cat("Мурзик"), new Cat("Мурка"),
                new Cat("Рыжуля"), new Cat("Дымок"),
                new Cat("Майло"), new Cat("Оскар"),
                new Cat("Барсик")};

        Bowl bowl = new Bowl(35);

        for (Cat num : array) {
            num.eat(bowl, 10);
            System.out.println(num.isFull() ? num.getName() + ": спасибо" : num.getName() + ": хочу кушать");
        }

        bowl.addFood(40);

        System.out.println(bowl.getAmountOfFood());

        for (Cat num : array) {
            num.eat(bowl, 10);
            System.out.println(num.isFull() ? num.getName() + ": спасибо" : num.getName() + ": хочу кушать");
        }

        System.out.println(Animal.getAnimalCount());
        System.out.println(Dog.getDogCount());
        System.out.println(Cat.getCatCount());
    }
}
