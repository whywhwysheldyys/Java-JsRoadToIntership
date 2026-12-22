public class Tasks {
    public static void main(String[] args) {
        Session s1 = new Session("Ivan");
        Session s2 = new Session("Olga");

        System.out.println("sessions: " + Session.getCreatedCount()); 
        System.out.println(s1.getUser() + " expired 45m: " + s1.isExpired(45)); 
        System.out.println(s2.getUser() + " expired 70m: " + s2.isExpired(70)); 
    }

    static class Session {
        public static final int MAX_MINUTES = 60;
        private static int createdCount = 0;

        private final String user;

        Session(String user) {
            this.user = user;
            createdCount++;
        }

        String getUser() {
            return user;
        }

        boolean isExpired(int elapsedMinutes) {
            return elapsedMinutes > MAX_MINUTES;
        }

        static int getCreatedCount() {
            return createdCount;
        }
    }
}