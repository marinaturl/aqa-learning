package lesson_6.task_1;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private final String name;
    private final String group;
    private int course;
    private final Map<String, Integer> grades;

    public Student(String name, String group, int course, Map<String, Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = new HashMap<>(grades);
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public void advanceCourse() {
        if (course < 5) {
            course++;
        }
    }

    public double getAverageGrade() {
        return (grades.get("ИБ") + grades.get("ООП") + grades.get("БД") + grades.get("ОС") + grades.get("ОАиП")) / 5.0;
    }
}
