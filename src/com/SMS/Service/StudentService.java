package com.SMS.Service;

import java.util.ArrayList;

import com.SMS.Entity.Student;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.printf("%-5s %-15s %-5s %-5s %-15s%n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("-------------------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id)
                return s;
        }
        return null;
    }

    public Student searchByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name))
                return s;
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        Student s = searchById(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }
}
