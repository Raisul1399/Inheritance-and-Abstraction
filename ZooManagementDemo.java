public class ZooManagementDemo {

    // Enum for type-safe food options
    enum FoodType {
        MEAT, SEEDS, FISH_FLAKES, PLANTS
    }

    // Abstract base class
    static abstract class Animal {
        protected String name;
        protected int age;
        protected String healthStatus;

        public Animal(String name, int age, String healthStatus) {
            this.name = name;
            this.age = age;
            this.healthStatus = healthStatus;
        }

        // Abstract method: every subclass MUST implement how it moves
        public abstract void move();

        // Method to be overridden by subclasses
        public void sound() {
            System.out.println(name + " makes a generic animal sound.");
        }

        // Overloaded feed() #1: single serving
        public void feed(FoodType food) {
            System.out.println("Feeding " + name + " a standard portion of " + food + ".");
        }

        // Overloaded feed() #2: specific quantity
        public void feed(FoodType food, int quantity) {
            System.out.println("Feeding " + name + " " + quantity + " units of " + food + ".");
        }

        public void displayInfo() {
            System.out.println("Name: " + name + " | Age: " + age + " | Health: " + healthStatus);
        }
    }

    // Subclass 1: Mammal
    static class Mammal extends Animal {
        private boolean hasFur;

        public Mammal(String name, int age, String healthStatus, boolean hasFur) {
            super(name, age, healthStatus);
            this.hasFur = hasFur;
        }

        @Override
        public void move() {
            System.out.println(name + " walks and runs on land.");
        }

        @Override
        public void sound() {
            System.out.println(name + " roars loudly!");
        }
    }

    // Subclass 2: Bird
    static class Bird extends Animal {
        private double wingSpan;

        public Bird(String name, int age, String healthStatus, double wingSpan) {
            super(name, age, healthStatus);
            this.wingSpan = wingSpan;
        }

        @Override
        public void move() {
            System.out.println(name + " flies through the air with a " + wingSpan + "m wingspan.");
        }

        @Override
        public void sound() {
            System.out.println(name + " chirps and tweets!");
        }
    }

    // Subclass 3: Fish
    static class Fish extends Animal {
        private String waterType;

        public Fish(String name, int age, String healthStatus, String waterType) {
            super(name, age, healthStatus);
            this.waterType = waterType;
        }

        @Override
        public void move() {
            System.out.println(name + " swims gracefully in " + waterType + " water.");
        }

        @Override
        public void sound() {
            System.out.println(name + " makes quiet bubbling noises.");
        }
    }

    public static void main(String[] args) {
        // storing subclasses as Animal references
        Animal lion = new Mammal("Leo", 5, "Healthy", true);
        Animal parrot = new Bird("Polly", 2, "Healthy", 0.45);
        Animal clownfish = new Fish("Nemo", 1, "Recovering", "salt");

        Animal[] zoo = { lion, parrot, clownfish };

        for (Animal animal : zoo) {
            animal.displayInfo();
            animal.move();
            animal.sound();
            System.out.println("---");
        }

        // Demonstrating overloaded feed() methods
        lion.feed(FoodType.MEAT, 5);
        parrot.feed(FoodType.SEEDS);
        clownfish.feed(FoodType.FISH_FLAKES, 2);
    }
}