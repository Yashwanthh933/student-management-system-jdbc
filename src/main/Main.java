package main;
import service.*;
import model.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

//--------------------------------
//Student Management System
//--------------------------------
//
//        1. Add Student
//
//2. View Student
//
//3. View All Students
//
//4. Update Name
//
//5. Update Phone
//
//6. Update Roll Number
//
//7. Delete Student
//
//8. Exit
public class Main
{
    public static void displayMenu()
    {
        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("1. Add Student");
        System.out.println("2. view Student");
        System.out.println("3.View All Students");
        System.out.println("4. Update Name");
        System.out.println("5.Update Phone Number");
        System.out.println("6.Update Roll Number");
        System.out.println("7.Delete Student");
        System.out.println("8.Exit");
    }
    public static void handleUserChoice(int choice) throws Exception {
        switch(choice) {
            case 1:
                handleAddStudent();
                break;
            case 2:
                handleViewStudent();
                break;
            case 3:
                handleViewAllStudents();
                break;
            case 4:
                handleUpdateName();
                break;
            case 5:
                handleUpdatePhoneNumber();
                break;
            case 6:
                handleUpdateRollNumber();
                break;
            case 7:
                handleDeleteStudent();
                break;
            case 8:
                System.out.println("Thanks for using the Console based Student management");
                System.exit(0);
            default:
                System.out.println("please enter the valid choice");
                break;
        }
    }
    private static void handleAddStudent() throws Exception {
        System.out.println("enter your name");
        String name = sc.nextLine();
        System.out.println("enter the rollNumber");
        String rollNumber = sc.nextLine();
        System.out.println("enter the branch");
        String branch = sc.nextLine();
        System.out.println("enter the phone number");
        String phone = sc.nextLine();
        System.out.println("enter the mail id");
        String mail = sc.nextLine();
        Student student = new Student(rollNumber,name,branch,phone,mail);
        service.addStudent(student);
    }
    private static void handleViewStudent() throws Exception {
        System.out.println("enter the rollnumber");
        String rollNumber = sc.nextLine();
        Student s = service.getStudent(rollNumber);
        displayStudentDetails(s);
    }
    private static void handleViewAllStudents() throws Exception {
        ArrayList<Student> list = service.viewAllStudents();
        for(Student s : list)
        {
            System.out.println("---------------------------------------------");
            displayStudentDetails(s);
        }
    }
    private static void handleUpdateName() throws Exception {
        System.out.println("enter the roll number");
        String rollNumber = sc.nextLine();
        System.out.println("enter the new Name");
        String newName = sc.nextLine();
        service.updateStudentName(rollNumber,newName);
    }
    private static  void handleUpdatePhoneNumber() throws Exception {
        System.out.println( " enter the roll Number");
        String rollNumber = sc.nextLine();
        System.out.println("enter the new Phone Number");
        String newPhone = sc.nextLine();
        service.updateStudentPhoneNumber(rollNumber,newPhone);
    }

    private static void handleUpdateRollNumber() throws Exception {
        System.out.println("enter the old roll number");
        String rollNumber = sc.nextLine();
        System.out.println("enter the new Roll Number");
        String newRollNumber = sc.nextLine();
        service.updateStudentRollNumber(rollNumber,newRollNumber);
    }
    private static void handleDeleteStudent() throws Exception {
        System.out.println("enter the roll number");
        String rollNumber = sc.nextLine();
        service.deleteStudent(rollNumber);
    }
    private static void displayStudentDetails(Student s)
    {
        System.out.println("roll Number :"+ s.getRollNumber());
        System.out.println("Name : "+ s.getName());
        System.out.println("Branch: "+ s.getBranch());
        System.out.println("phone Number "+ s.getPhone());
        System.out.println("mail Id "+s.getMail());

    }
    static private Scanner sc;
    static private StudentService service;

    public static void main(String[] args) throws Exception {
        sc = new Scanner(System.in);
        service = new StudentService();
        while(true)
        {
            System.out.println("---------------------------------------------");
            displayMenu();
            System.out.println("enter your choice");
            int choice = sc.nextInt();
            sc.nextLine();
            handleUserChoice(choice);
            System.out.println("----------------------------------------------");
        }

    }

}