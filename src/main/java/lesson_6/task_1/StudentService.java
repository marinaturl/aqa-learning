package lesson_6.task_1;

import java.util.Iterator;
import java.util.Set;

public class StudentService {
    private final Set<Student> students;

    public StudentService(Set<Student> students) {
        this.students = students;
    }

    public void removeStudents() {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3) {
                iterator.remove();
            }
        }
    }

    public void moveNextCourse() {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                if (student.getCourse() == 5) {
                    System.out.println("Студент " + student.getName() + " допущен к защите диплома.");
                } else {
                    student.advanceCourse();
                }
            }
        }
    }
}
