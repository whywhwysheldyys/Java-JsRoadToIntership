import java.util.Map;
import java.util.Optional;

public class Examples {
    public static void main(String[] args) {
        Map<String, String> emailsByUser = Map.of(
                "ivan", "ivan@example.com",
                "olga", "  "
        );

        String emailIvan = findValidEmail(emailsByUser, "ivan")
                .orElse("no-reply@example.com");
        String emailOlga = findValidEmail(emailsByUser, "olga")
                .orElseGet(() -> buildFallbackEmail("olga"));

        System.out.println(emailIvan); 
        System.out.println(emailOlga); 
    }

    static Optional<String> findValidEmail(Map<String, String> map, String user) {
        return Optional.ofNullable(map.get(user))
                .map(String::trim)
                .filter(s -> !s.isBlank());
    }

    static String buildFallbackEmail(String user) {
        return user + "@fallback.local";
    }
}