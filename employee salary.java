class Employee {
    String name;
    int employeeId;
    private double salary;

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }

    public double getSalary() {
        return salary;
    }

    void increaseSalary() {
        salary = salary + (salary * 10 / 100);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();

        e1.name = "vyshnavi";
        e1.employeeId = 101;
        e1.setSalary(20000);

        e1.increaseSalary();

        System.out.println(e1.getSalary());
    }
}