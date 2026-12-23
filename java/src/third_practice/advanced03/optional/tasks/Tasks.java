import java.util.Map;
import java.util.Optional;

public class Tasks {
    public static void main(String[] args) {
        Map<Integer, String> roles = Map.of(
                1, "admin",
                2, "  ",
                3, "user"
        );

        System.out.println(findRoleByUserId(roles, 1).orElse("guest")); 
        System.out.println(findRoleByUserId(roles, 2).orElse("guest")); 
        System.out.println(requireRole(roles, 3));                     

        try {
            requireRole(roles, 99);
        } catch (IllegalArgumentException ex) {
            System.out.println("caught: " + ex.getMessage());
        }
    }

    static Optional<String> findRoleByUserId(Map<Integer, String> roles, int id) {
        if (roles == null) return Optional.empty();

        return Optional.ofNullable(roles.get(id))
                .map(String::trim)
                .filter(role -> !role.isEmpty());
    }

    static String requireRole(Map<Integer, String> roles, int id) {
        return findRoleByUserId(roles, id)
                .map(String::toUpperCase)
                .orElseThrow(() -> new IllegalArgumentException("Role not found for id=" + id));
    }
}