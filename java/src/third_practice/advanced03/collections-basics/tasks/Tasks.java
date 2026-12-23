import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tasks {
    public static void main(String[] args) {
        List<String> raw = List.of("java", "  ", "spring", "java", "gradle");
        List<String> clean = filterNonEmpty(raw);
        Map<String, Integer> counts = countOccurrences(clean);

        System.out.println("clean: " + clean);   
        System.out.println("counts: " + counts);
    }

    static List<String> filterNonEmpty(List<String> items) {
        List<String> result = new ArrayList<>();
        if (items == null) return result;

        for (String item : items) {
            if (item != null && !item.isBlank()) {
                result.add(item.trim());
            }
        }
        return result;
    }

    static Map<String, Integer> countOccurrences(List<String> words) {
        Map<String, Integer> counts = new HashMap<>();
        if (words == null) return counts;

        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
        }
        return counts;
    }
}