public class EmployeeManagementDemo {

    // Base class
    static class Employee {
        protected String name;
        protected int id;
        protected double salary;
        // 'final' prevents subclasses or methods from reassigning the company name
        public final String companyName = "TechCorp Inc.";

        public Employee(String name, int id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = salary;
        }

        // 'final' method: subclasses cannot override this core behavior
        public final String getCompanyName() {
            return companyName;
        }

        // Overloaded bonus() #1: based on performance rating (1 to 5)
        public double bonus(int performanceRating) {
            return salary * (performanceRating * 0.02);
        }

        // Overloaded bonus() #2: based on number of products sold and commission per unit
        public double bonus(int productsSold, double commissionPerProduct) {
            return productsSold * commissionPerProduct;
        }

        // Overloaded bonus() #3: flat bonus amount
        public double bonus(double flatAmount) {
            return flatAmount;
        }

        // Method to be overridden by subclasses
        public void jobDescription() {
            System.out.println(name + " is a general employee at " + companyName + ".");
        }
    }

    // Subclass 1: Manager
    static class Manager extends Employee {
        private int teamSize;

        public Manager(String name, int id, double salary, int teamSize) {
            super(name, id, salary);
            this.teamSize = teamSize;
        }

        @Override
        public void jobDescription() {
            System.out.println(name + " (Manager) oversees a team of " + teamSize + " people at " + getCompanyName() + ".");
        }
    }

    // Subclass 2: Technician
    static class Technician extends Employee {
        private String specialty;

        public Technician(String name, int id, double salary, String specialty) {
            super(name, id, salary);
            this.specialty = specialty;
        }

        @Override
        public void jobDescription() {
            System.out.println(name + " (Technician) maintains and troubleshoots " + specialty + " systems.");
        }
    }

    // Subclass 3: Salesperson
    static class Salesperson extends Employee {
        private String region;

        public Salesperson(String name, int id, double salary, String region) {
            super(name, id, salary);
            this.region = region;
        }

        @Override
        public void jobDescription() {
            System.out.println(name + " (Salesperson) drives client accounts and sales in the " + region + " region.");
        }
    }

    public static void main(String[] args) {
        Manager mgr = new Manager("Alice", 101, 95000, 12);
        Technician tech = new Technician("Bob", 102, 72000, "Network Infrastructure");
        Salesperson sales = new Salesperson("Charlie", 103, 60000, "North America");

        // Demonstrating overridden jobDescription()
        mgr.jobDescription();
        tech.jobDescription();
        sales.jobDescription();

        System.out.println();

        // Demonstrating overloaded bonus() methods
        System.out.printf("Alice's performance bonus (Rating 5): $%.2f%n", mgr.bonus(5));
        System.out.printf("Bob's flat spot bonus: $%.2f%n", tech.bonus(1500.00));
        System.out.printf("Charlie's sales bonus (40 units @ $50): $%.2f%n", sales.bonus(40, 50.0));
    }
}