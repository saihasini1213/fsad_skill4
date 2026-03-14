package com.klu;
public class Student {
 private int studentId;
    private String name;
    private int year;
    private Course course;
   private String email;
    private String phoneNumber;
// Constructor Injection
    public Student(int studentId, String name, int year) {
        this.studentId = studentId;
        this.name = name;
        this.year = year;
    }
    
public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public Course getCourse() {
		return course;
	}

	public String getEmail() {
		return email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	// Setter Injection
    public void setCourse(Course course) {
        this.course = course;
    }
public void setEmail(String email) {
        this.email = email;
    }
public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
// Display method (each detail in a separate line)
    public void display() {
        System.out.println("Student ID      : " + studentId);
        System.out.println("Student Name    : " + name);
        System.out.println("Academic Year   : " + year);
        System.out.println("Email           : " + email);
        System.out.println("Phone Number    : " + phoneNumber);
        System.out.println("Course          : " + course);
    }
}