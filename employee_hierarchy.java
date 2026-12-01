
class Employee {
    String name;
    double salary;

    // Parent class constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Common method
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Child class Developer
class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    void displayDeveloperDetails() {
        displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

// Child class Manager
class Manager extends Employee {
    int teamSize;

    Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    void displayManagerDetails() {
        displayDetails();
        System.out.println("Team Size: " + teamSize);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Developer object
        Developer d = new Developer("Rahul", 50000, "Java");

        System.out.println("Developer Details:");
        d.displayDeveloperDetails();

        System.out.println();

        // Manager object
        Manager m = new Manager("Priya", 80000, 10);

        System.out.println("Manager Details:");
        m.displayManagerDetails();
    }
}
