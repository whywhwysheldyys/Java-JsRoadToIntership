import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Examples {
    public static void main(String[] args) {
        BookKey k1 = new BookKey("978-1", "Java Notes");
        BookKey k2 = new BookKey("978-1", "Java Notes");

        Set<BookKey> set = new HashSet<>();
        set.add(k1);
        System.out.println("contains k2: " + set.contains(k2)); 

        Map<BookKey, Integer> stock = new HashMap<>();
        stock.put(k1, 5);
        System.out.println("stock k2: " + stock.get(k2)); 

        List<BookKey> books = List.of(
                new BookKey("3", "Spring"),
                new BookKey("1", "Java"),
                new BookKey("2", "Java")
        );

        List<BookKey> sorted = books.stream()
                .sorted(Comparator.comparing(BookKey::title)
                        .thenComparing(BookKey::isbn))
                .toList();

        System.out.println("sorted: " + sorted);
    }

    record BookKey(String isbn, String title) implements Comparable<BookKey> {
        @Override
        public int compareTo(BookKey other) {
            return this.isbn.compareTo(other.isbn);
        }
    }

    static class LegacyUser {
        private final String email;

        LegacyUser(String email) {
            this.email = Objects.requireNonNull(email);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof LegacyUser that)) return false;
            return email.equals(that.email);
        }

        @Override
        public int hashCode() {
            return Objects.hash(email);
        }
    }
}