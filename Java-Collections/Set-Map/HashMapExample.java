
import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(1, "Rahul");
        students.put(2, "Priya");
        students.put(1, "Anu");

        System.out.println(students);
    }
}
