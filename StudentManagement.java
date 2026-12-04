import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNumber;
    private int[] marks;

    public Student(String name, int rollNumber, int[] marks) {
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

    public int[] getMarks() {
        return marks;
    }

    public void setMark(int subjectIndex, int mark) {
        marks[subjectIndex] = mark;
    }
}

public class StudentManagement {

    private static final String[] SUBJECTS = {
        "Java",
        "DBMS",
        "Computer Networks",
        "Software Testing",
        "Cloud Computing"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int userChoice;

        System.out.println("==============================================");
        System.out.println("           STUDENT MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        do {
            System.out.println("\n--------------- MAIN MENU ----------------");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Generate Student Result Card");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Subject Marks");
            System.out.println("6. Class Statistics");
            System.out.println("7. Exit");
            System.out.println("------------------------------------------");

            userChoice = readInt(sc, "Enter your choice: ", 1, 7);

            switch (userChoice) {
                case 1:
                    addStudents(sc, students);
                    break;

                case 2:
                    displayAllStudents(students);
                    break;

                case 3:
                    generateResultCard(sc, students);
                    break;

                case 4:
                    deleteStudent(sc, students);
                    break;

                case 5:
                    updateMarks(sc, students);
                    break;

                case 6:
                    showStatistics(students);
                    break;

                case 7:
                    System.out.println("\nThank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

                    } while (userChoice != 7);

        sc.close();
    }

    private static void addStudents(Scanner sc, ArrayList<Student> students) {
        System.out.println("\n--------------- ADD STUDENT ----------------");

        int totalStudents = readInt(sc, "How many students do you want to add? ", 1, 1000);

        for (int i = 1; i <= totalStudents; i++) {
            System.out.println("\nEnter details of student " + i);

            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter student name: ");
                name = sc.nextLine().trim();
            }

            int rollNumber = readInt(sc, "Enter roll number: ", 1, Integer.MAX_VALUE);

            while (findStudentByRoll(students, rollNumber) != null) {
                System.out.println("This roll number already exists.");
                rollNumber = readInt(sc, "Enter a different roll number: ", 1, Integer.MAX_VALUE);
            }

            int[] marks = new int[SUBJECTS.length];

            System.out.println("\nEnter marks (0-100):");
            for (int j = 0; j < SUBJECTS.length; j++) {
                marks[j] = readInt(sc, SUBJECTS[j] + ": ", 0, 100);
            }

            Student student = new Student(name, rollNumber, marks);
            students.add(student);

            System.out.println("Student added successfully!");
        }
    }

    private static void displayAllStudents(ArrayList<Student> students) {
        System.out.println("\n--------------- ALL STUDENTS ----------------");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println("\nName: " + student.getName());
            System.out.println("Roll Number: " + student.getRollNumber());

            int total = 0;
            boolean passed = true;

            for (int i = 0; i < SUBJECTS.length; i++) {
                int mark = student.getMarks()[i];
                System.out.println(SUBJECTS[i] + ": " + mark + "/100");
                total += mark;

                if (mark < 33) {
                    passed = false;
                }
            }

            double percentage = total / (double) SUBJECTS.length;
            System.out.println("Total: " + total + "/" + (SUBJECTS.length * 100));
            System.out.printf("Percentage: %.2f%%%n", percentage);
            System.out.println("Grade: " + calculateGrade(percentage));
            System.out.println("Result: " + (passed ? "PASS" : "FAIL"));
            System.out.println("---------------------------------------------");
        }
    }

    private static void generateResultCard(Scanner sc, ArrayList<Student> students) {
        System.out.println("\n--------------- RESULT CARD ----------------");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

                int rollNumber = readInt(sc, "Enter student roll number: ", 1, Integer.MAX_VALUE);
        Student student = findStudentByRoll(students, rollNumber);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        int total = 0;
        boolean passed = true;

        System.out.println("\n================================================");
        System.out.println("             STUDENT RESULT CARD");
        System.out.println("          ACADEMIC PERFORMANCE REPORT");
        System.out.println("================================================");
        System.out.println("Student Name : " + student.getName());
        System.out.println("Roll Number  : " + student.getRollNumber());
        System.out.println("------------------------------------------------");
        System.out.printf("%-25s %s%n", "SUBJECT", "MARKS");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < SUBJECTS.length; i++) {
            int mark = student.getMarks()[i];
            System.out.printf("%-25s %d/100%n", SUBJECTS[i], mark);
            total += mark;

            if (mark < 33) {
                passed = false;
            }
        }

        double percentage = total / (double) SUBJECTS.length;

        System.out.println("------------------------------------------------");
        System.out.println("Total Marks  : " + total + "/" + (SUBJECTS.length * 100));
        System.out.printf("Percentage   : %.2f%%%n", percentage);
        System.out.println("Grade        : " + calculateGrade(percentage));
        System.out.println("Result       : " + (passed ? "PASS" : "FAIL"));
        System.out.println("================================================");
        System.out.println("              END OF RESULT CARD");
        System.out.println("================================================");
    }

    private static void deleteStudent(Scanner sc, ArrayList<Student> students) {
        System.out.println("\n--------------- DELETE STUDENT ----------------");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        int rollNumber = readInt(sc, "Enter roll number to delete: ", 1, Integer.MAX_VALUE);
        Student student = findStudentByRoll(students, rollNumber);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully.");
    }

    private static void updateMarks(Scanner sc, ArrayList<Student> students) {
        System.out.println("\n--------------- UPDATE MARKS ----------------");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        int rollNumber = readInt(sc, "Enter student roll number: ", 1, Integer.MAX_VALUE);
        Student student = findStudentByRoll(students, rollNumber);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\nSelect subject to update:");
        for (int i = 0; i < SUBJECTS.length; i++) {
            System.out.println((i + 1) + ". " + SUBJECTS[i]
                    + " (Current marks: " + student.getMarks()[i] + ")");
        }

                int subjectChoice = readInt(sc, "Enter subject number: ", 1, SUBJECTS.length);
        int newMarks = readInt(sc, "Enter new marks (0-100): ", 0, 100);

        student.setMark(subjectChoice - 1, newMarks);

        System.out.println(SUBJECTS[subjectChoice - 1] + " marks updated successfully.");
    }

    private static void showStatistics(ArrayList<Student> students) {
        System.out.println("\n--------------- CLASS STATISTICS ----------------");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        double totalPercentages = 0;
        double highestPercentage = -1;
        double lowestPercentage = 101;
        Student highestStudent = null;
        Student lowestStudent = null;

        for (Student student : students) {
            int total = 0;

            for (int mark : student.getMarks()) {
                total += mark;
            }

            double percentage = total / (double) SUBJECTS.length;
            totalPercentages += percentage;

            if (percentage > highestPercentage) {
                highestPercentage = percentage;
                highestStudent = student;
            }

            if (percentage < lowestPercentage) {
                lowestPercentage = percentage;
                lowestStudent = student;
            }
        }

        double classAverage = totalPercentages / students.size();

        System.out.println("Total Students: " + students.size());
        System.out.println("Highest Percentage: " + String.format("%.2f", highestPercentage)
                + "% (" + highestStudent.getName() + ")");
        System.out.println("Lowest Percentage: " + String.format("%.2f", lowestPercentage)
                + "% (" + lowestStudent.getName() + ")");
        System.out.printf("Class Average: %.2f%%%n", classAverage);
    }

    private static Student findStudentByRoll(ArrayList<Student> students, int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }

        return null;
    }

    private static String calculateGrade(double percentage) {
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 70) {
            return "C";
        } else if (percentage >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    private static int readInt(Scanner sc, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                int value = Integer.parseInt(input);

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}
