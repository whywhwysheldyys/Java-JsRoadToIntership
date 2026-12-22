public class Examples {
    public static void main(String[] args) {
        Animal generic = new Animal("Rex");
        Animal dog = new Dog("Buddy", "Corgi");

        generic.speak(); 
        dog.speak();     
    }

    static class Animal {
        protected final String name;

        Animal(String name) {
            this.name = name;
        }

        void speak() {
            System.out.println(name + " makes a sound");
        }
    }

    static class Dog extends Animal {
        private final String breed;

        Dog(String name, String breed) {
            super(name); // инициализируем поле родителя
            this.breed = breed;
        }

        @Override
        void speak() {
            System.out.println(name + " (" + breed + ") barks");
        }
    }
}