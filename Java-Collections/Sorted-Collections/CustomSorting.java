
import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class CustomSorting {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Anu", 85));
        students.add(new Student("Riya", 95));
        students.add(new Student("Sam", 75));

        students.sort((s1, s2) ->
            Integer.compare(s2.marks, s1.marks));

        for (Student s : students) {
            System.out.println(s.name + " " + s.marks);
        }
    }
}
