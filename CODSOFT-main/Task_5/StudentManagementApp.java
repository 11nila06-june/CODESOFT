import java.io.*;
import java.util.*;

/*
 * ---------------------------------------------------------------
 *  STUDENT MANAGEMENT SYSTEM 
 *  Author: priya Dharshini (Intern Project)
 *  Date: April 2026
 *  Description:
 *     Console-based Student Management System built using Java OOP
 *     and file handling. Supports adding, editing, deleting, and
 *     searching student records with input validation.
 * ---------------------------------------------------------------
 */

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String rollNumber;
    private String grade;
    private String email;

    // Constructor
    public Student(String name, String rollNumber, String grade, String email) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.email = email;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return String.format("Roll No: %s | Name: %s | Grade: %s | Email: %s",
                rollNumber, name, grade, email);
    }
}

// Management System Class
class StudentManagementSystem {
    private List<Student> students;
    private static final String FILE_NAME = "students.dat";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadData();
    }

    // Add new student
    public void addStudent(Student s) {
        students.add(s);
        saveData();
        System.out.println(" Student added successfully.");
    }

    // Remove student by roll number
    public void removeStudent(String roll) {
        boolean found = false;
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getRollNumber().equalsIgnoreCase(roll)) {
                iterator.remove();
                found = true;
                break;
            }
        }
        if (found) {
            saveData();
            System.out.println(" Student removed successfully.");
        } else {
            System.out.println(" Student with Roll No " + roll + " not found.");
        }
    }

    // Search student by roll number
    public void searchStudent(String roll) {
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(roll)) {
                System.out.println(" Student Found:");
                System.out.println(s);
                return;
            }
        }
        System.out.println(" No student found with Roll No " + roll);
    }

    // Edit existing student details
    public void editStudent(String roll, Scanner sc) {
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(roll)) {
                System.out.println(" Editing details for: " + s.getName());
                System.out.print("Enter new name (press Enter to skip): ");
                sc.nextLine(); // consume leftover newline
                String newName = sc.nextLine();
                if (!newName.trim().isEmpty()) s.setName(newName);

                System.out.print("Enter new grade (press Enter to skip): ");
                String newGrade = sc.nextLine();
                if (!newGrade.trim().isEmpty()) s.setGrade(newGrade);

                System.out.print("Enter new email (press Enter to skip): ");
                String newEmail = sc.nextLine();
                if (!newEmail.trim().isEmpty()) s.setEmail(newEmail);

                saveData();
                System.out.println(" Student details updated successfully.");
                return;
            }
        }
        System.out.println(" Student not found.");
    }

    // Display all students
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println(" No student records found.");
        } else {
            System.out.println("\n STUDENT LIST:");
            students.forEach(System.out::println);
        }
    }

    // Save student data to file
    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
        } catch (IOException e) {
            System.out.println(" Error saving data: " + e.getMessage());
        }
    }

    // Load student data from file
    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            students = (List<Student>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(" Error loading data. Starting with empty list.");
            students = new ArrayList<>();
        }
    }
}

// Main Class — User Interface
public class StudentManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        System.out.println(" Welcome to Sree Varsha's Student Management System ");

        while (true) {
            System.out.println("\n=========== MENU ===========");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Edit Student Details");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            String choice = sc.next();

            switch (choice) {
                case "1":
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Roll Number: ");
                    String roll = sc.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    // Input validation
                    if (name.isEmpty() || roll.isEmpty() || grade.isEmpty() || email.isEmpty()) {
                        System.out.println(" All fields are required. Student not added.");
                        break;
                    }

                    sms.addStudent(new Student(name, roll, grade, email));
                    break;

                case "2":
                    System.out.print("Enter Roll Number to remove: ");
                    sms.removeStudent(sc.next());
                    break;

                case "3":
                    System.out.print("Enter Roll Number to search: ");
                    sms.searchStudent(sc.next());
                    break;

                case "4":
                    System.out.print("Enter Roll Number to edit: ");
                    sms.editStudent(sc.next(), sc);
                    break;

                case "5":
                    sms.displayAll();
                    break;

                case "6":
                    System.out.println(" Exiting the system... Have a great day!");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid option. Please try again.");
            }
        }
    }
}

