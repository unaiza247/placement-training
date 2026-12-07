
import java.util.HashMap;

public class FrequencyCount {
    public static void main(String[] args) {

        String[] fruits = {
            "Apple", "Mango", "Apple",
            "Orange", "Mango", "Apple"
        };

        HashMap<String, Integer> map = new HashMap<>();

        for (String fruit : fruits) {
            map.put(fruit, map.getOrDefault(fruit, 0) + 1);
        }

        System.out.println(map);
    }
}
