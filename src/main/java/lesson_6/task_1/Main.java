package lesson_6.task_1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Билл Гейтс", "ПМИ", 1, createGrades(5, 4, 3, 2, 2)));
        students.add(new Student("Стив Джобс", "ИС", 1, createGrades(4, 4, 3, 2, 2)));
        students.add(new Student("Джефф Безос", "ИС", 1, createGrades(2, 3, 4, 4, 3)));
        students.add(new Student("Ларри Пейдж", "ПМИ", 2, createGrades(3, 4, 3, 4, 2)));
        students.add(new Student("Сергей Брин", "ПМИ", 2, createGrades(5, 4, 3, 3, 3)));
        students.add(new Student("Джан Кум", "ИС", 2, createGrades(4, 4, 4, 4, 4)));
        students.add(new Student("Ларри Эллисон", "ПМИ", 3, createGrades(5, 5, 5, 5, 5)));
        students.add(new Student("Алан Тьюринг", "ИС", 3, createGrades(2, 2, 2, 2, 2)));
        students.add(new Student("Ян Лекун", "ИС", 3, createGrades(3, 3, 3, 3, 3)));
        students.add(new Student("Майкл Делл", "ПМИ", 4, createGrades(3, 4, 4, 5, 4)));
        students.add(new Student("Дрю Хьюстон", "ПМИ", 4, createGrades(5, 4, 3, 3, 4)));
        students.add(new Student("Дженсен Хуанг", "ИС", 4, createGrades(5, 4, 3, 4, 3)));
        students.add(new Student("Павел Дуров", "ПМИ", 5, createGrades(5, 4, 3, 2, 5)));
        students.add(new Student("Марк Цукерберг", "ИС", 5, createGrades(2, 2, 3, 2, 2)));
        students.add(new Student("Илон Маск", "ИС", 5, createGrades(3, 3, 2, 3, 3)));

        StudentService studentService = new StudentService(students);

        studentService.removeStudents();
        System.out.println(students.size());
        studentService.moveNextCourse();

        printStudents(students, 4);
    }

    public static Map<String, Integer> createGrades(int ib, int oop, int db, int os, int oap) {
        Map<String, Integer> grades = new HashMap<>();
        grades.put("ИБ", ib);
        grades.put("ООП", oop);
        grades.put("БД", db);
        grades.put("ОС", os);
        grades.put("ОАиП", oap);
        return grades;
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println(course + " КУРС");
        boolean isFound = false;
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
                isFound = true;
            }
        }
        if (!isFound) {
            System.out.println("На данном курсе нет студентов");
        }
    }
}
