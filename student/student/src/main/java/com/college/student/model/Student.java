package com.college.student.model;

public class Student {
    private int studentid;
    private String studentName;
    private int age;
    private String gender;
    private String department;
    private String email;
    private double marks;

    
    public Student(int studentid, String studentName, int age, String gender, String department, String email,
            double marks) {
        this.studentid = studentid;
        this.studentName = studentName;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.email = email;
        this.marks = marks;
    }
    public int getStudentid() {
        return studentid;
    }
    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    @Override 
    public String toString(){
        return "student id"+studentid+
            "student Name"+studentName+
            "age :"+age+
            "gender :"+gender+
            "department :"+department+
            "email :"+email+
            "marks :"+marks;
    }
}
