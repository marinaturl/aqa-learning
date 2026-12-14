package lesson_5.task_1_2_3;

public class Main {
    public static void main(String[] args) {
        String[][] myArray = {
                {"2", "4", "8", "9"},
                {"12", "45", "67", "89"},
                {"25", "35", "23"},
                {"145", "267", "390", "66"}
        };
        String[][] secondArray = {
                {"1", "3", "5", "7"},
                {"11", "33", "55", "77"},
                {"250", "350", "230", "330"},
                {"45", "67", "Hello!", "44"}
        };
        String[][] thirdArray = {
                {"451", "673", "895", "327"},
                {"211", "333", "355", "477"},
                {"50", "20", "110", "80"},
                {"6", "5", "4", "3"}
        };

        sumArraySafely(myArray);
        sumArraySafely(secondArray);
        sumArraySafely(thirdArray);
    }


    public static void sumArraySafely(String[][] array) {
        try {
            int sum = ArrayUtil.sumArray(array);
            System.out.println(sum);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println(e.getMessage());
        }
    }
}
