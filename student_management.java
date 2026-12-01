class Student {
    String name;
    int rollNumber;
    int marks;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    void calculateGrade() {
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
    }

    public static void main(String[] args) {


        Student s1 = new Student();
        s1.name = "ram";
        s1.rollNumber = 101;
        s1.marks = 95;

    
        Student s2 = new Student();
        s2.name = "john";
        s2.rollNumber = 102;
        s2.marks = 80;

        Student s3 = new Student();
        s3.name = "joe";
        s3.rollNumber = 103;
        s3.marks = 45;

        
        s1.displayDetails();
        s1.calculateGrade();

        System.out.println("");

        
        s2.displayDetails();
        s2.calculateGrade();

        System.out.println("");

    
        s3.displayDetails();
        s3.calculateGrade();
    }
}




