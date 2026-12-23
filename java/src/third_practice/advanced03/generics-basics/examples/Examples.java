import java.util.List;

public class Examples {
    public static void main(String[] args) {
        ApiResponse<String> ok = ApiResponse.ok("created");
        ApiResponse<Integer> count = ApiResponse.ok(42);

        System.out.println(ok.data());                 
        System.out.println(Examples.<String>firstOrNull(List.of()));
        System.out.println(sumNumbers(List.of(1, 2.5, 3L))); 
    }

    static <T> T firstOrNull(List<T> items) {
        if (items == null || items.isEmpty()) return null;
        return items.get(0);
    }

    static double sumNumbers(List<? extends Number> values) {
        double sum = 0.0;
        for (Number value : values) {
            sum += value.doubleValue();
        }
        return sum;
    }

    record ApiResponse<T>(boolean success, T data) {
        static <T> ApiResponse<T> ok(T data) {
            return new ApiResponse<>(true, data);
        }
    }
}