public class Tasks {
    public static void main(String[] args) {
        for (HttpOutcome outcome : HttpOutcome.values()) {
            System.out.println(describeOutcome(outcome));
        }
    }

    enum HttpOutcome {
        OK(200, false),
        NOT_FOUND(404, false),
        TOO_MANY_REQUESTS(429, true),
        BAD_GATEWAY(502, true);

        private final int code;
        private final boolean retryable;

        HttpOutcome(int code, boolean retryable) {
            this.code = code;
            this.retryable = retryable;
        }

        int code() {
            return code;
        }

        boolean retryable() {
            return retryable;
        }
    }

    static String describeOutcome(HttpOutcome outcome) {
        return switch (outcome) {
            case OK -> outcome.code() + ": ок";
            case NOT_FOUND -> outcome.code() + ": не найдено";
            case TOO_MANY_REQUESTS, BAD_GATEWAY -> outcome.code() + ": повторить позже";
        };
    }
}