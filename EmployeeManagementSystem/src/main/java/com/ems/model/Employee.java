package com.ems.model;

public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private double baseSalary;
    private int yearsOfExperience;
    
    public Employee() {
    }
    
    public Employee(int employeeId, String firstName, String lastName, String email, 
                   String department, double baseSalary, int yearsOfExperience) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.baseSalary = baseSalary;
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public int getEmployeeId() {
        return employeeId;
    }
    
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public double getBaseSalary() {
        return baseSalary;
    }
    
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public double calculateBonus() {
        return baseSalary * 0.1 * yearsOfExperience;
    }
    
    public void displayEmployeeInfo() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + getFullName());
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Base Salary: $" + baseSalary);
        System.out.println("Years of Experience: " + yearsOfExperience);
        System.out.println("Bonus: $" + calculateBonus());
    }
    
    @Override
    public String toString() {
        return "Employee{" +
               "employeeId=" + employeeId +
               ", fullName='" + getFullName() + '\'' +
               ", email='" + email + '\'' +
               ", department='" + department + '\'' +
               ", baseSalary=" + baseSalary +
               ", yearsOfExperience=" + yearsOfExperience +
               '}';
    }
}
