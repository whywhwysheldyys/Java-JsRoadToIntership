public class Tasks {
    public static void main(String[] args) {
        Employee emp = new Employee("Anna");
        Employee dev = new Developer("Max", "Java");

        System.out.println(emp.describe());
        System.out.println(dev.describe());
    }

    static class Employee {
        protected final String name;

        Employee(String name) {
            this.name = name;
        }

        String describe() {
            return "Employee: " + name;
        }
    }

    static class Developer extends Employee {
        private final String language;

        Developer(String name, String language) {
            super(name);
            this.language = language;
        }

        @Override
        String describe() {
            return "Developer: " + name + " (" + language + ")";
        }
    }
}