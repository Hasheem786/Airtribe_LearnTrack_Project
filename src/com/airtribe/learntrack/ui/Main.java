package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.Scanner;

public class Main {

    private static StudentService studentService = new StudentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to LearnTrack ===");
        boolean exit = false;

        while (!exit) {
            System.out.println("\n1. Add Student\n2. View All Students\n3. Exit");
            System.out.print("Select an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addNewStudent();
                        break;
                    case 2:
                        studentService.displayAllStudents();
                        break;
                    case 3:
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    private static void addNewStudent() {
        System.out.print("Enter First Name: ");
        String fname = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lname = scanner.nextLine();
        System.out.print("Enter Batch: ");
        String batch = scanner.nextLine();

        int id = IdGenerator.getNextStudentId();
        Student s = new Student(id, fname, lname, batch);
        studentService.addStudent(s);
    }
}
