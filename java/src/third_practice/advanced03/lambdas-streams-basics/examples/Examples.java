import java.util.List;

public class Examples {
    public static void main(String[] args) {
        List<String> names = List.of(" anna ", "bob", "  ", "alex", "bob");

        List<String> normalized = names.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .map(String::toUpperCase)
                .toList();

        System.out.println(normalized); 
    }
}