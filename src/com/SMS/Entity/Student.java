package com.SMS.Entity;

public class Student {
	
    private int studentId;
    private String name;
    private int age;
    private int grade;
    private String contact;

    public Student(int studentId, String name, int age, int grade, String contact) {
        this.studentId = studentId;
        this.name = name;
        setAge(age);
        setGrade(grade);
        this.contact = contact;
    }

    // Validation
    public void setAge(int age) {
        if (age <= 0)
            throw new IllegalArgumentException("Age must be positive");
        this.age = age;
    }

    public void setGrade(int grade) {
        if (grade < 1 || grade > 12)
            throw new IllegalArgumentException("Grade must be between 1 and 12");
        this.grade = grade;
    }

    // Getters
    public int getStudentId() {
    	return studentId; 
    	}
    public String getName() { 
    	return name;
    	}
    public int getAge() { 
    	return age; 
    	}
    public int getGrade() { 
    	return grade;
    	}
    public String getContact() { 
    	return contact;
    	}

    public void setName(String name) { 
    	this.name = name;
    	}
    public void setContact(String contact) { 
    	this.contact = contact;
    	}

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-5d %-5d %-15s",
                studentId, name, age, grade, contact);
    }
}
