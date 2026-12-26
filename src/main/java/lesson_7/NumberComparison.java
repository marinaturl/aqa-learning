package lesson_7;

public class NumberComparison {
    public int compare(int a, int b) {
        if (a > b) {
            return 1;
        }
        if (a == b) {
            return 0;
        }
        return -1;
    }
}
