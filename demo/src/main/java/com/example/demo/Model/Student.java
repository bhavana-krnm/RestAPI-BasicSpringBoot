package com.example.demo.Model;

public class Student {
    private int studentId;
    private String studentName;
    private int age;
    private String gender;
    private String department;
    private String email;
    private double  marks;
    public Student(){
        
    }
   /*  Student(int studentId,String studentName,int age,String gender,String department,String email,double marks){
        this.studentId=studentId;
        this.studentName=studentName;
        this.age=age;
        this.gender=gender;
        this.department=department;
        this.email=email;
        this.marks=marks;
    }
        */
    public int getId(){
        return studentId;
    }
    public String getName() {
    return studentName;
    }
    public int getAge() {
    return age;
    }
    public String getGender() {
    return gender;
    }
    public String getDept() {
    return department;
    }
    public String getEmail() {
    return email;
    }
    public double getMarks() {
    return marks;
    }
    	public void setStudentId(int studentId) {
		this.studentId=studentId;
	}
	public void setStudentName(String studentName) {
		this.studentName=studentName;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public void setGender(String gender) {
		this.gender=gender;
	}
	public void setDepartment(String department) {
		this.department=department;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setMarks(double marks) {
		this.marks=marks;
	}
    public void display() {
	    System.out.println("Student Id: " + studentId);
		System.out.println("Student Name: " + studentName);
		System.out.println("Age: " + age);
		System.out.println("Gender: " + gender);
		System.out.println("Department: " + department);
		System.out.println("Email: " + email);
		System.out.println("Marks: " + marks);
	}






}
