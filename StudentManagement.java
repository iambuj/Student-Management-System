import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNumber;
    private double marks;

    public Student(String name , int rollNumber , double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
    return name;
    }

    public int getRollNumber() {
    return rollNumber;
    }

    public double getMarks() {
    return marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("    STUDENT MANAGEMENT SYSTEM    ");
        System.out.println("================================");

        System.out.println();

        System.out.println("Welcome!");

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
        System.out.println("Enter details of student " + i);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        Student s = new Student(name, rollNumber, marks);
        students.add(s);
        }
        System.out.print("Enter the roll Number to search for student : ");
        int findStudent = sc.nextInt();

        
        
        for (Student s : students) {
        System.out.println("Name: " + s.getName());
        System.out.println("Roll Number: " + s.getRollNumber());
        System.out.println("Marks: " + s.getMarks());
        System.out.println("================================");
        }
    }
}
