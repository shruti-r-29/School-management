
public class Student extends Person {

    private String department;
    private double marks;

    public Student(int id, String name, int age, String department, double marks) {
        super(id, name, age);
        this.department = department;
        this.marks = marks;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 80) {
            return "B";
        } else if (marks >= 70) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
    }
}
