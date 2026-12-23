import java.util.List;

public class Tasks {
    public static void main(String[] args) {
        Result<String> res = Result.success("token-123");
        System.out.println(res.isSuccess() + ": " + res.value()); 

        Result<String> err = Result.failure("invalid credentials");
        System.out.println(err.isSuccess() + ": " + err.error()); 

        System.out.println(maxOrNull(List.of(10, 42, 7)));           
        System.out.println(maxOrNull(List.of("java", "spring")));    
        System.out.println(maxOrNull(List.<Integer>of()));           
    }

    static <T extends Comparable<T>> T maxOrNull(List<T> items) {
        if (items == null || items.isEmpty()) return null;

        T max = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            T current = items.get(i);
            if (current.compareTo(max) > 0) {
                max = current;
            }
        }
        return max;
    }

    record Result<T>(T value, String error) {
        static <T> Result<T> success(T value) {
            return new Result<>(value, null);
        }

        static <T> Result<T> failure(String error) {
            return new Result<>(null, error);
        }

        boolean isSuccess() {
            return error == null;
        }
    }
}