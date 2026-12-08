
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(3, "Anu");
        students.put(1, "Riya");
        students.put(2, "Sam");
        students.put(1, "Priya");

        System.out.println(students);
    }
}
