import java.util.List;

public class Tasks {
    public static void main(String[] args) {
        System.out.println(sumEvenSquares(List.of(1, 2, 3, 4))); 
        System.out.println(longUniqueWords(
                List.of("Java", "API", "spring", "java", "IO", "gradle"), 4
        )); 
    }

    static int sumEvenSquares(List<Integer> numbers) {
        if (numbers == null) return 0;

        return numbers.stream()
                .filter(n -> n != null && n % 2 == 0)
                .mapToInt(n -> n * n)
                .sum();
    }

    static List<String> longUniqueWords(List<String> words, int minLen) {
        if (words == null) return List.of();

        return words.stream()
                .filter(w -> w != null && !w.isBlank())
                .map(w -> w.trim().toLowerCase())
                .filter(w -> w.length() >= minLen)
                .distinct()
                .sorted()
                .toList();
    }
}