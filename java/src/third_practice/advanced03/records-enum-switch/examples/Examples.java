public class Examples {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.PAID;
        System.out.println(status.canCancel()); 

        String label = switch (status) {
            case NEW -> "Создан";
            case PAID -> "Оплачен";
            case SHIPPED, DELIVERED -> "В пути или доставлен";
            case CANCELLED -> "Отменён";
        };

        ApiError err = new ApiError(404, "Book not found");
        System.out.println(label + " | " + err);
    }

    enum OrderStatus {
        NEW, PAID, SHIPPED, DELIVERED, CANCELLED;

        boolean canCancel() {
            return this == NEW || this == PAID;
        }
    }

    record ApiError(int code, String message) {
        ApiError {
            if (message == null || message.isBlank()) {
                message = "Unknown error";
            }
        }
    }
}