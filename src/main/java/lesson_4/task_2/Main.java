package lesson_4.task_2;

public class Main {
    private static void info(Shape shape) {
        System.out.printf("%s - периметр: %.2f, площадь: %.2f, цвет: %s, цвет границ: %s.%n",
                shape.getClass().getSimpleName(),
                shape.calculatePerimeter(),
                shape.calculateArea(),
                shape.getFillColor(),
                shape.getBorderColor());
    }

    public static void main(String[] args) {
        Shape circle1 = new Circle(25);
        circle1.setColor("синий", "фиолетовый");

        Shape triangle1 = new Triangle(5, 7, 10);
        triangle1.setColor("желтый", "зеленый");

        Shape rectangle1 = new Rectangle(480, 236);
        rectangle1.setColor("красный", "оранжевый");

        info(circle1);
        info(triangle1);
        info(rectangle1);
    }
}
