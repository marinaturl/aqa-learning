package lesson_5.task_1_2_3;

public class ArrayUtil {
    public static int sumArray(String[][] myArray) throws MyArraySizeException, MyArrayDataException {
        if (myArray.length != 4) {
            throw new MyArraySizeException("Неверное количество строк");
        }
        int sum = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i].length != 4) {
                throw new MyArraySizeException("Неверное количество элементов в строке " + (i + 1));
            }
            for (int j = 0; j < myArray[i].length; j++) {
                try {
                    sum += Integer.parseInt(myArray[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Неверные данные в ячейке [" + i + "][" + j + "]");
                }
            }
        }
        return sum;
    }
}
