import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Examples {
    public static void main(String[] args) {
        List<String> tags = new ArrayList<>();
        tags.add("java");
        tags.add("spring");
        tags.add("java");

        System.out.println("first: " + tags.get(0));      
        System.out.println("size: " + tags.size());        
        System.out.println("has spring: " + tags.contains("spring")); 

        Map<String, Integer> scores = new HashMap<>();
        scores.put("Ivan", 10);
        scores.put("Olga", 25);
        scores.put("Ivan", 15);

        System.out.println("Ivan: " + scores.get("Ivan")); // 15
        System.out.println("Max: " + scores.getOrDefault("Max", 0)); // 0
    }
}