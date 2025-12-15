package com.SMS.Test;

import java.util.Scanner;

import com.SMS.Entity.Student;
import com.SMS.Service.StudentService;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Name");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();

                        System.out.print("Grade: ");
                        int grade = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Contact: ");
                        String contact = sc.nextLine();

                        service.addStudent(new Student(id, name, age, grade, contact));
                        System.out.println("Student added successfully.");
                        break;

                    case 2:
                        service.viewAll();
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        Student s1 = service.searchById(sc.nextInt());
                        System.out.println(s1 != null ? s1 : "Student not found");
                        break;

                    case 4:
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        Student s2 = service.searchByName(sc.nextLine());
                        System.out.println(s2 != null ? s2 : "Student not found");
                        break;

                    case 5:
                        System.out.print("Enter ID to delete: ");
                        System.out.println(
                                service.deleteStudent(sc.nextInt())
                                        ? "Deleted successfully"
                                        : "Student not found");
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                sc.nextLine();
            }
        }
    }
}
