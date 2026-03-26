package com.students;

public class Test {
    public static void main(String[] args) {

        StudentDAO s = new StudentDAO();

        s.addStudent(1, "abc", "abc@gmail.com");
        s.getStudentById(1);

        s.updateStudentEmail(1, "new@gmail.com");
        s.getAllStudents();

        s.deleteStudent(1);
        s.getAllStudents();
    }
}