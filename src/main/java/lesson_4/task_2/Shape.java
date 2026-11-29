package lesson_4.task_2;

public interface Shape {
    void setColor(String fillColor, String borderColor);

    String getFillColor();

    String getBorderColor();

    double calculateArea();

    double calculatePerimeter();

    default double calculatePerimeter(double... sides) {
        double perimeter = 0;
        for (double side : sides) {
            perimeter += side;
        }
        return perimeter;
    }
}

