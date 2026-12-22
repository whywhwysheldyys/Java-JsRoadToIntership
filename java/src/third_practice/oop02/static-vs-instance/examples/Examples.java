public class Examples {
    public static void main(String[] args) {
        User u1 = new User("Anna");
        User u2 = new User("Max");

        System.out.println(u1.getName());          
        System.out.println(u2.getName());          
        System.out.println(User.getTotalUsers());  
    }

    static class User {
        private static int totalUsers = 0; 
        private final String name;        

        User(String name) {
            this.name = name;
            totalUsers++;
        }

        String getName() {
            return name;
        }

        static int getTotalUsers() {
            return totalUsers;
        }
    }
}