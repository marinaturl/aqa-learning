package lesson_4.task_1;

public class Bowl {
    private int amountOfFood;

    public Bowl(int amountOfFood) {
        if (amountOfFood < 0) {
            System.out.println("Некорректное значение");
        } else {
            this.amountOfFood = amountOfFood;
        }
    }

    public int getAmountOfFood() {
        return amountOfFood;
    }

    public void addFood(int newAmountOfFood) {
        if (newAmountOfFood >= 0) {
            amountOfFood += newAmountOfFood;
        } else {
            System.out.println("Некорректное значение");
        }
    }

    public boolean removeFood(int food) {
        if (food <= 0 || amountOfFood < food) {
            System.out.println("Некорректное значение");
            return false;
        } else {
            amountOfFood -= food;
            return true;
        }
    }
}


