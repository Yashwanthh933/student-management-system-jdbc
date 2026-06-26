package model;

public class Student {
    private String rollNumber;
    private String name;
    private String branch;
    private String phoneNumber;
    private String mail;

    public Student(String rollNumber, String name, String branch, String phoneNumber,String mail)
    {
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.phoneNumber = phoneNumber;
        this.mail = mail;
    }

    public String getRollNumber()
    {
        return this.rollNumber;
    }
    public String getName()
    {
        return this.name;
    }
    public String getPhone()
    {
        return this.phoneNumber;
    }
    public String getbranch()
    {
        return this.branch;
    }

    public String getBranch() {
        return this.branch;
    }
    public String getMail() { return this.mail;}

}
