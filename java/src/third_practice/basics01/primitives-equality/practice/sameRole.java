public class sameRole {
    public static void main(String[] args) {
        System.out.println(isSameRole("ADMIN", "ADMIN"));
        System.out.println(isSameRole("ADMIN", null));
        System.out.println(isSameRole(null, "ADMIN"));

        System.out.println(sameIntegerValue(127, 127));
        System.out.println(sameIntegerValue(1000, 1000));
        System.out.println(sameIntegerValue(1000, null));

    }

    static boolean isSameRole(String expected, String actual) {
        return Object.equals(expected, actual);
    }

    static boolean sameIntegerValue(Integer a, Integer b) {
         return Object.equals(a, b);
    }
}