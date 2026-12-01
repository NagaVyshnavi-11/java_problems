
class Employee {

    String name;
    int employeeId;
    private double salary;

    
    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        setSalary(salary);
    }


    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative");
        }
    }

    
    public void increaseSalary() {
        salary = salary + (salary * 0.10);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee emp = new Employee("Vyshnavi", 101, 30000);

        System.out.println("Employee Name: " + emp.name);
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Original Salary: " + emp.getSalary());

        emp.increaseSalary();

        System.out.println("Updated Salary: " + emp.getSalary());
    }
}
