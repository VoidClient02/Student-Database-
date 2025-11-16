package daoapp;

import java.util.List;
import java.util.Scanner;
import za.ac.tut.bl.StudentDB;
import za.ac.tut.entity.Student;
import java.sql.SQLException;

public class DAOApp {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    StudentDB studentDB = null;

    try {
        // Initialize database connection
        String dbURL = "jdbc:derby://localhost:1527/StudentDB";
        String username = "app";
        String password = "123";

        studentDB = new StudentDB(dbURL, username, password);
        System.out.println("Connected to database successfully!");

        // Display menu using int choice for loop control
        int choice = 0;
        while (choice != 6) {
        System.out.println("\nPlease select one of the following options:");
        System.out.println("1 - add student");
        System.out.println("2 - delete student");
        System.out.println("3 - update student");
        System.out.println("4 - get student");
        System.out.println("5 - get all students");
        System.out.println("6 - exit");

        // Get user choice
        System.out.print("Your choice: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number!");
            scanner.next(); // Clear invalid input
            System.out.print("Your choice: ");
        }
        choice = scanner.nextInt();
        scanner.nextLine(); // Clear the buffer

        switch (choice) {
        case 1:
            System.out.println("\n--- Add Student ---");
            System.out.print("Please enter student number: ");
            int addStudNum = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Please enter student name: ");
            String addName = scanner.nextLine().trim();
            System.out.print("Please enter student surname: ");
            String addSurname = scanner.nextLine().trim();

            Student addStudent = new Student(addStudNum, addName, addSurname);
            boolean addSuccess = studentDB.add(addStudent);

            if (addSuccess) {
                System.out.println("Student added successfully!");
            } else {
                System.out.println("Failed to add student!");
            }
            break;

        case 2:
            System.out.println("\n--- Delete Student ---");
            System.out.print("Please enter student number to delete: ");
            int deleteStudNum = scanner.nextInt();
            scanner.nextLine();

            Student deleteStudent = new Student();
            deleteStudent.setStudNum(deleteStudNum);
            boolean deleteSuccess = studentDB.delete(deleteStudent);

            if (deleteSuccess) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Failed to delete student or student not found!");
            }
            break;

        case 3:
            System.out.println("\n--- Update Student ---");
            System.out.print("Please enter student number to update: ");
            int updateStudNum = scanner.nextInt();
            scanner.nextLine();

            // First check if student exists
            Student existingStudent = studentDB.get(updateStudNum);
            if (existingStudent == null) {
                System.out.println("Student not found!");
                break;
            }

            System.out.print("Please enter new name (current: " + existingStudent.getName() + "): ");
            String updateName = scanner.nextLine().trim();
            System.out.print("Please enter new surname (current: " + existingStudent.getSurname() + "): ");
            String updateSurname = scanner.nextLine().trim();

            Student updatedStudent = new Student(updateStudNum, updateName, updateSurname);
            boolean updateSuccess = studentDB.update(updatedStudent);

            if (updateSuccess) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Failed to update student!");
            }
            break;

        case 4:
            System.out.println("\n--- Get Student ---");
            System.out.print("Please enter student number: ");
            int getStudNum = scanner.nextInt();
            scanner.nextLine();

            Student student = studentDB.get(getStudNum);
            if (student != null) {
                System.out.println(student);
            } else {
                System.out.println("Student not found!");
            }
            break;

        case 5:
            System.out.println("\n--- All Students ---");
            List<Student> students = studentDB.getAll();

            if (students != null && !students.isEmpty()) {
                for (Student s : students) {
                    System.out.println(s);
                }
            } else {
                System.out.println("No students found in database!");
            }
            break;

        case 6:
            System.out.println("Goodbye!");
            break;

        default:
            System.out.println("Invalid choice! Please try again.");
        }
    }

    } catch (SQLException ex) {
        System.err.println("Database connection error: " + ex.getMessage());
    } catch (Exception ex) {
        System.err.println("Error: " + ex.getMessage());
    } finally {
        scanner.close();
    }
    }
}

/*
ALTERNATIVE WAY OF WRITING IT WITH HELPER METHODS:
package daoapp;

import java.util.List;
import java.util.Scanner;
import za.ac.tut.bl.StudentDB;
import za.ac.tut.entity.Student;
import java.sql.SQLException;

public class DAOApp {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentDB studentDB;

    public static void main(String[] args) {
        try {
            // Setup database connection
            setupDatabase();
            
            // Show menu and handle choices
            showMenu();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Program ended.");
        }
    }

    // Method to setup database connection
    private static void setupDatabase() throws SQLException {
        String databaseURL = "jdbc:derby://localhost:1527/StudentsDB";
        String username = "app";
        String password = "123";
        
        studentDB = new StudentDB(databaseURL, username, password);
        System.out.println("Connected to database!");
    }

    // Method to show menu and handle user choices
    private static void showMenu() {
        int userChoice = 0;
        
        while (userChoice != 6) {
            // Print menu options
            printMenuOptions();
            
            // Get user's choice
            userChoice = getUserChoice();
            
            // Handle the user's choice
            handleChoice(userChoice);
        }
    }

    // Method to print menu options
    private static void printMenuOptions() {
        System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
        System.out.println("1. Add new student");
        System.out.println("2. Delete student");
        System.out.println("3. Update student");
        System.out.println("4. Find student");
        System.out.println("5. Show all students");
        System.out.println("6. Exit");
        System.out.println("================================");
    }

    // Method to get user's choice
    private static int getUserChoice() {
        System.out.print("Enter your choice (1-6): ");
        
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number!");
            scanner.next();
            System.out.print("Enter your choice (1-6): ");
        }
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear input buffer
        return choice;
    }

    // Method to handle user's choice
    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addNewStudent();
                break;
            case 2:
                deleteStudent();
                break;
            case 3:
                updateStudent();
                break;
            case 4:
                findStudent();
                break;
            case 5:
                showAllStudents();
                break;
            case 6:
                System.out.println("Thank you for using the system!");
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    // Method to add a new student
    private static void addNewStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        
        System.out.print("Enter student number: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter first name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter surname: ");
        String surname = scanner.nextLine();
        
        Student newStudent = new Student(number, name, surname);
        boolean success = studentDB.add(newStudent);
        
        if (success) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    // Method to delete a student
    private static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");
        
        System.out.print("Enter student number to delete: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        
        Student student = new Student();
        student.setStudNum(number);
        boolean success = studentDB.delete(student);
        
        if (success) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found or could not be deleted.");
        }
    }

    // Method to update a student
    private static void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");
        
        System.out.print("Enter student number to update: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        
        // Check if student exists
        Student currentStudent = studentDB.get(number);
        if (currentStudent == null) {
            System.out.println("Student not found!");
            return;
        }
        
        System.out.println("Current details: " + currentStudent);
        
        System.out.print("Enter new first name: ");
        String newName = scanner.nextLine();
        
        System.out.print("Enter new surname: ");
        String newSurname = scanner.nextLine();
        
        Student updatedStudent = new Student(number, newName, newSurname);
        boolean success = studentDB.update(updatedStudent);
        
        if (success) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    // Method to find a student
    private static void findStudent() {
        System.out.println("\n--- FIND STUDENT ---");
        
        System.out.print("Enter student number: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        
        Student student = studentDB.get(number);
        
        if (student != null) {
            System.out.println("Student found: " + student);
        } else {
            System.out.println("Student not found!");
        }
    }

    // Method to show all students
    private static void showAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        
        List<Student> students = studentDB.getAll();
        
        if (students == null || students.isEmpty()) {
            System.out.println("No students in database.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
            System.out.println("Total students: " + students.size());
        }
    }
}
*/