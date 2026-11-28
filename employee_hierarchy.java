class Employee {
    String name;
    double salary;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    void showDeveloper() {
        display();
        System.out.println("Language: " + programmingLanguage);
    }
}

class Manager extends Employee {
    int teamSize;

    void showManager() {
        display();
        System.out.println("Team Size: " + teamSize);
    }
}

class Main {
    public static void main(String[] args) {

        // Developer Object
        Developer d = new Developer();

        d.name = "vyshnavi";
        d.salary = 30000;
        d.programmingLanguage = "Java";

        d.showDeveloper();

        System.out.println("--------------");

        // Manager Object
        Manager m = new Manager();

        m.name = "Rahul";
        m.salary = 50000;
        m.teamSize = 10;

        m.showManager();
    }
}