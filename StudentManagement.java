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

    public void setMarks(double marks) {
        this.marks = marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean found = false;
        System.out.println("================================");
        System.out.println("    STUDENT MANAGEMENT SYSTEM    ");
        System.out.println("================================");

        System.out.println();

        System.out.println("Welcome!");
        ArrayList<Student> students = new ArrayList<>();

        int userChoice = 0;
        while(userChoice != 6) {
            System.out.println("---------------------------------");
            System.out.println("""
            1. Add Student
            2. Display All Students
            3. Search Student
            4. Delete Student
            5. Update Student Marks
            6. Exit""");
            System.out.println("---------------------------------");

            System.out.print("Enter Your Choice : ");
            userChoice = sc.nextInt();
            if(userChoice == 1){
                System.out.println("---------------------------------");
                System.out.print("Enter the number of Students : ");
                int totalStudents = sc.nextInt();
                sc.nextLine();
                System.out.println();
                for (int i = 1; i <= totalStudents; i++) {
                    System.out.println("Enter details of student " + i);

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter roll number: ");
                    int rollNumber = sc.nextInt();
                    boolean duplicateRollNumber = false;
                    for (Student existingStudent : students) {
                        if (existingStudent.getRollNumber() == rollNumber) {
                            duplicateRollNumber = true;
                            break;
                        }
                    }
                    if (duplicateRollNumber) {
                        System.out.println("Roll number already exists. Please enter the student details again.");
                        sc.nextLine();
                        i--;
                        continue;
                    }

                    double marks = -1;
                    while(marks < 0 || marks > 100){
                        System.out.print("Enter marks: ");
                        marks = sc.nextDouble();
                        sc.nextLine();

                        if(marks < 0 || marks > 100) {
                        System.out.println("------------------------");
                        System.out.println("Enter valid marks...");
                        System.out.println("------------------------");
                        }
                    }
                    Student s = new Student(name, rollNumber, marks);
                    students.add(s);
                    
                    System.out.println("---------------------------------");
                    System.out.println("Students Added Successfully...");
                    System.out.println("---------------------------------");
                }
                
            }

            else if(userChoice == 2) {
                System.out.println();

                if(students.size() == 0) {
                    System.out.println("No Students Record Found...");
                }
                else{
                    for (Student s : students) {
                    System.out.println("Name: " + s.getName());
                    System.out.println("Roll Number: " + s.getRollNumber());
                    System.out.println("Marks: " + s.getMarks());
                    System.out.println("================================");
                    }

                    System.out.println();
                }
            }
            else if(userChoice == 3) {
                System.out.println("---------------------------------");
                found = false;
                if(students.size() == 0) {
                    System.out.println("Empty Student Record...");
                }
                else{
                    System.out.print("Enter the roll Number to search for student : ");
                    int findStudent = sc.nextInt();

                    System.out.println();
                    for(int i = 0; i  < students.size(); i++) {
                        if (students.get(i).getRollNumber() == findStudent) {
                        System.out.println("Name : " + students.get(i).getName());
                        System.out.println("Roll number : " + students.get(i).getRollNumber());
                        System.out.println("Marks : " + students.get(i).getMarks());

                        found = true;
                        }
                    }
                }
                if(!found){
                    System.out.println("Student Not Found ");
                }

                System.out.println();
            }

            else if(userChoice == 4) {
                System.out.println("---------------------------------");
                found = false;

                if(students.size() == 0) {
                    System.out.println("""
                        Empty Student Record...

                        Service Unavailable 😭.
                    """);
                }
                else{

                    System.out.print("Enter roll number of student to delete: ");
                    int deleteStudent = sc.nextInt();

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getRollNumber() == deleteStudent) {
                            students.remove(i);
                            found = true;
                            System.out.println();
                            System.out.println("Student deleted successfully!");
                            break;
                        }
                    }
                }
                if (!found) {
                    System.out.println("Student Not Found...");
                }

                System.out.println();
            }
            else if(userChoice == 5) {
                System.out.println("---------------------------------");

                found = false;

                if(students.size() == 0) {
                    System.out.println("Empty Student Record...");
                }

                else{   
                    System.out.print("Enter the roll number of the student to update its marks : ");
                    int updateUser = sc.nextInt();
                    for(int i = 0; i < students.size(); i++) {
                        if(students.get(i).getRollNumber() == updateUser) {
                            System.out.print("Enter the new Marks : ");
                            double newMarks = sc.nextDouble();

                            students.get(i).setMarks(newMarks);
                            found = true;

                            System.out.println();

                            System.out.println("Student Updated successfully!");

                            break;
                        }
                    }
                }
                if(!found) {
                    System.out.println("Student Not Found...");
                }
            }
            else if(userChoice == 6) {
                System.out.println("---------------------------------");
                System.out.println("Thanks for using Our Servies...");
                System.out.println("---------------------------------");
            }
            else{
                System.out.println("---------------------------------");
                System.out.println("""
                    Invalid Choice 😭
                    Enter valid Choice ...
                """);
                System.out.println("---------------------------------");
            }
        }

        if(students.isEmpty()) {
            System.out.println("No Student Records Found...");
        }
        else{
        double totalMarks = 0;
        double highestMarks = 0;

        for(int i = 0; i < students.size(); i++) {
            totalMarks += students.get(i).getMarks();

            if(highestMarks < students.get(i).getMarks()) {
                highestMarks = students.get(i).getMarks();
            }
        }
        double lowestMarks = students.get(0).getMarks();
        for(int i = 1; i < students.size(); i++) {
            if(lowestMarks > students.get(i).getMarks()) {
                lowestMarks = students.get(i).getMarks();
            }
        }
        double averageMarks = totalMarks/students.size();
        
        System.out.println("Total Students = " + students.size());
        System.out.println("Highest Marks = " + highestMarks);
        System.out.println("Lowest Marks = " + lowestMarks);
        System.out.println("Average Marks : " + averageMarks);
        System.out.println("---------------------------------");
        }
    }
}