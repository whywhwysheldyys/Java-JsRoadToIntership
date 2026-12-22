public class tasks {
    public static void main(String[] args) {

        System.out.println(normalizeSlug("  Spring Boot Guide  ")); // spring-boot-guide
        System.out.println(normalizeSlug(null));                  // ""
        System.out.println(countWords("  java   core   2026 "));  // 3
        System.out.println(countWords("   "));                    // 0
    }

    static String normalizeSlug(String raw) {
        if (raw == null) return "";
        String[] parts = raw.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append('-');
            sb.append(parts[i]);
        }
        return sb.toString();
    }

    static int countWords(String text) {
        if (text == null) return 0;
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return 0;
        return trimmed.split("\\s+").length;
    }
}