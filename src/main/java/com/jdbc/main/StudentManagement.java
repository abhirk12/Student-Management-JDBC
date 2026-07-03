package com.jdbc.main;

import com.jdbc.service.StudentService;
import com.jdbc.service.StudentServiceImpl;
import com.jdbc.pojo.Student;
import com.jdbc.custom_exception.StudentNotFoundException;
import com.jdbc.custom_exception.DatabaseConnectionException;

import java.util.*;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service;

        try {
            service = new StudentServiceImpl();
        } catch (DatabaseConnectionException e) {
            System.out.println("❌ Could not connect to database: " + e.getMessage());
            return; // exit gracefully
        }

        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> {
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter course: ");
                    String course = sc.nextLine();

                    int marks;
                    while (true) {
                        System.out.print("Enter marks: ");
                        String input = sc.nextLine();
                        try {
                            marks = Integer.parseInt(input);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid integer for marks.");
                        }
                    }
                    service.addStudent(new Student(0, name, course, marks));
                    System.out.println("✅ Student added successfully!");
                }

                case 2 -> {
                    List<Student> students = service.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        students.forEach(System.out::println);
                    }
                }

                case 3 -> {
                    sc.nextLine();
                    int id;
                    while (true) {
                        System.out.print("Enter ID to update: ");
                        String input = sc.nextLine();
                        try {
                            id = Integer.parseInt(input);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid integer for ID.");
                        }
                    }

                    System.out.print("Enter new name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter new course: ");
                    String course = sc.nextLine();

                    int marks;
                    while (true) {
                        System.out.print("Enter new marks: ");
                        String input = sc.nextLine();
                        try {
                            marks = Integer.parseInt(input);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid integer for marks.");
                        }
                    }

                    try {
                        service.updateStudent(new Student(id, name, course, marks));
                        System.out.println("✅ Student updated successfully!");
                    } catch (StudentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    try {
                        int id = sc.nextInt();
                        service.deleteStudent(id);
                        System.out.println("✅ Student deleted successfully!");
                    } catch (StudentNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a valid integer for ID.");
                        sc.nextLine();
                    }
                }

                case 5 -> {
                    System.out.print("Enter ID to search: ");
                    try {
                        int id = sc.nextInt();
                        Student s = service.getStudentById(id);
                        System.out.println("✅ Found: " + s);
                    } catch (StudentNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter a valid integer for ID.");
                        sc.nextLine();
                    }
                }

                case 6 -> {
                    System.out.println("Exiting program... Goodbye!");
                    System.exit(0);
                }

                default -> System.out.println("Invalid input! Please enter a number between 1 and 6.");
            }
        }
    }
}
