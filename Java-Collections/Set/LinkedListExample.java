import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> fruits = new LinkedList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.addFirst("Banana");

        System.out.println(fruits);
    }
}
