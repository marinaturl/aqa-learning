package lesson_5.task_4;

public class Main {
    public static void main(String[] args) {
        int[] nums = {12, 13, 14, 15, 16};
        try {
            System.out.println(nums[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Недопустимый индекс");
        }
    }
}
