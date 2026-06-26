package service;
import model.*;

import java.io.IOException;
import java.sql.*;
import db.*;
import java.util.*;
public class StudentService {
    private Connection conn;
    //private PreparedStatement prepSt;

    public StudentService()
            throws SQLException, IOException {
        conn =DBConnection.createConnection();
    }
    public void addStudent(Student student) throws Exception
    {
        String name = normaliseName(student.getName());
        String rollNumber = normaliseRollNumber(student.getRollNumber());
        String branch = normaliseBranch(student.getBranch());
        String mail = normaliseMail(student.getMail());
        String phoneNumber = normalisePhone(student.getPhone());

        if(isValidMail(mail) && validPhone(phoneNumber)) {
            PreparedStatement prepSt = conn.prepareStatement("insert into student values(?,?,?,?,?)");
            prepSt.setString(1, rollNumber);
            prepSt.setString(2, name);
            prepSt.setString(3, branch);
            prepSt.setString(4, phoneNumber);
            prepSt.setString(5, mail);
            int rowsAffected = prepSt.executeUpdate();
            if (rowsAffected <= 0) {
                throw new IllegalArgumentException("please provide valid details");
            } else {
                System.out.println("student added successfully");
            }
            prepSt.close();
        }

    }
    public  ArrayList<Student> viewAllStudents() throws Exception
    {
        PreparedStatement prepSt = conn.prepareStatement("select * from student");
        ArrayList<Student> list = new ArrayList<>();
        ResultSet rs = prepSt.executeQuery();
        while(rs.next())
        {
            String name = rs.getString("name");
            String rollNumber = rs.getString("rollNumber");
            String branch = rs.getString("branch");
            String phone =  rs.getString("phoneNumber");
            String mail = rs.getString("mail");
            Student student = new Student(rollNumber,name,branch,phone,mail);
            list.add(student);
        }
        prepSt.close();
        return list;
    }
    public void updateStudentName(String rollNumber,String name) throws Exception
    {
        rollNumber = normaliseRollNumber(rollNumber);
        name = normaliseName(name);
        if(!isValidName(name))
        {
            throw new IllegalArgumentException("Please provide valid name");
        }
        PreparedStatement prepSt = conn.prepareStatement("update student set name = ? where rollNumber = ?");
        prepSt.setString(1,name);
        prepSt.setString(2,rollNumber);
        int rowsUpdated = prepSt.executeUpdate();
        if(rowsUpdated ==0)
        {
            throw new IllegalArgumentException("No Records found!");
        }
        else
        {
            System.out.println("updated Successfully");
        }
        prepSt.close();
    }
    public  void updateStudentPhoneNumber(String rollNumber,String newPhone) throws Exception
    {
        rollNumber = normaliseRollNumber(rollNumber);
        PreparedStatement prep =  conn.prepareStatement("update student set phoneNumber = ? where rollNumber = ? ");
        prep.setString(1,newPhone);
        prep.setString(2,rollNumber);
        int rowsUpdated = prep.executeUpdate();
        if(rowsUpdated>0)
        {
            System.out.println("student roll number updated Successfully");
        }
        else {
            throw new IllegalArgumentException("No records found!");
        }
        prep.close();

    }
    public  void updateStudentRollNumber(String rollNumber,String newRollNumber) throws Exception
    {
        rollNumber = normaliseRollNumber(rollNumber);
        PreparedStatement prep = conn.prepareStatement("update student set rollNumber = ? where rollNumber = ?");
        prep.setString(1,normaliseRollNumber(newRollNumber));
        prep.setString(2,rollNumber);
        int rowsUpdated = prep.executeUpdate();
        if(rowsUpdated>0)
        {
            System.out.println("Student roll number updated Successfully");
        }
        else {
            throw new IllegalArgumentException("No Records Found!");
        }
        prep.close();

    }
    public  Student getStudent(String rollNumber)throws Exception
    {
        PreparedStatement prepSt = conn.prepareStatement("select * from student where rollNumber = ?");
        prepSt.setString(1,rollNumber);
        ResultSet rs = prepSt.executeQuery();

        if(rs.next())
        {
            String name  = rs.getString("name");
            rollNumber  = rs.getString("rollNumber");
            String branch=  rs.getString("branch");
            String phoneNumber = rs.getString("phoneNumber");
            String mail = rs.getString("mail");
            prepSt.close();
            return new Student(rollNumber,name,branch,phoneNumber,mail);
        }
        else {
            throw new IllegalArgumentException("No Records found!");
        }
    }

    public  void deleteStudent(String rollNumber) throws Exception
    {
        PreparedStatement prepSt = conn.prepareStatement("delete  from student where rollNumber = ?");
        prepSt.setString(1,rollNumber);
        int rowsDeleted =  prepSt.executeUpdate();
        if(rowsDeleted == 0)
        {
            System.out.println("no records found");
        }
        else {
            System.out.println(rowsDeleted + "records deleted Successfully");
        }
        prepSt.close();
    }

    private boolean validPhone(String phone)
    {
        String normalisedPhone = normalisePhone(phone);

        return normalisedPhone.matches("^\\d{10}$");
    }

    private boolean isValidMail(String mail)
    {
        String normalisedMail = normaliseMail(mail);

        return normalisedMail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
    private String normalisePhone(String phone)
    {
        phone  = phone.trim();
        int i = 0;
        while(i<phone.length() && phone.charAt(i)=='0')
        {
            i++;
        }
        phone = i != (phone.length()-1) ? phone.substring(i,phone.length()):"";
        return phone.toLowerCase();

    }
    private String normaliseMail(String mail)
    {
        return mail.trim().toLowerCase();

    }
    private String normaliseName(String name)
    {
        return name.trim().toLowerCase();

    }
    private String normaliseBranch(String branch)
    {
        return branch.trim().toLowerCase();

    }
    private String normaliseRollNumber(String rollNumber)
    {
        return rollNumber.trim().toLowerCase();
    }
    private boolean isValidName(String name)
    {
        if(name == null || name.length() == 0)
        {
            return false;
        }
        return true;
    }
}
