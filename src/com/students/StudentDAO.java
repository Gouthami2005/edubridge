package com.students;

class StudentDAO {

    int id;
    String name;
    String email;
    public boolean addStudent(int i, String n, String e) 
    {
        id = i;
        name = n;
        email = e;
        return true;
    }

    public void getStudentById(int i) 
    {
        if (id == i) 
        {
            System.out.println(id + " " + name + " " + email);
        }
        else 
        {
            System.out.println("Student not found");
        }
    }

    public void getAllStudents() 
    {
        System.out.println(id + " " + name + " " + email);
    }

    public boolean updateStudentEmail(int i, String newEmail) 
    {
        if (id == i)
        {
            email = newEmail;
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int i)
    {
        if (id == i) 
        {
            id = 0;
            name = null;
            email = null;
            return true;
        }
        return false;
    }
}