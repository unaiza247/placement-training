
import java.util.*;

class Student implements Comparable<Student> {

    int age;

    Student(int age) {
        this.age = age;
    }

    public int compareTo(Student s) {
        return this.age - s.age;
    }
}

public class ComparableComparatorExample {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(21));
        students.add(new Student(18));
        students.add(new Student(20));

        // Comparable sorting
        Collections.sort(students);

        System.out.println("Comparable:");
        for (Student s : students) {
            System.out.println(s.age);
        }

        // Comparator sorting
        students.sort((s1, s2) -> s2.age - s1.age);

        System.out.println("Comparator:");
        for (Student s : students) {
            System.out.println(s.age);
        }
    }
}
