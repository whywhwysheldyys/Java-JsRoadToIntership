import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Tasks {
    public static void main(String[] args) {
        Set<OrderId> uniqueOrders = new HashSet<>();
        uniqueOrders.add(new OrderId("BY", 101));
        uniqueOrders.add(new OrderId("BY", 101));
        uniqueOrders.add(new OrderId("PL", 101));
        System.out.println("unique count: " + uniqueOrders.size()); 

        List<TaskItem> tasks = List.of(
                new TaskItem("Write tests", 2),
                new TaskItem("Fix login", 1),
                new TaskItem("Add docs", 2)
        );

        List<TaskItem> ordered = tasks.stream()
                .sorted(Comparator.comparingInt(TaskItem::priority)
                        .thenComparing(TaskItem::title, String.CASE_INSENSITIVE_ORDER))
                .toList();

        System.out.println("ordered: " + ordered);
    }

    static class OrderId {
        private final String region;
        private final int number;

        OrderId(String region, int number) {
            this.region = region;
            this.number = number;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof OrderId orderId)) return false;
            return number == orderId.number && Objects.equals(region, orderId.region);
        }

        @Override
        public int hashCode() {
            return Objects.hash(region, number);
        }
    }

    record TaskItem(String title, int priority) {}
}