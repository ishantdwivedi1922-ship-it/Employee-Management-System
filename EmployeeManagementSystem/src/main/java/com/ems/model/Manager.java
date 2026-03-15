package com.ems.model;

import com.ems.service.SalaryCalculator;

public class Manager extends Employee {
    private String teamName;
    private int teamSize;
    private double managementAllowance;
    
    public Manager() {
        super();
    }
    
    public Manager(int employeeId, String firstName, String lastName, String email, 
                   String department, double baseSalary, int yearsOfExperience,
                   String teamName, int teamSize) {
        super(employeeId, firstName, lastName, email, department, baseSalary, yearsOfExperience);
        this.teamName = teamName;
        this.teamSize = teamSize;
        this.managementAllowance = baseSalary * 0.2;
    }
    
    public String getTeamName() {
        return teamName;
    }
    
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    
    public int getTeamSize() {
        return teamSize;
    }
    
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
    
    public double getManagementAllowance() {
        return managementAllowance;
    }
    
    public void setManagementAllowance(double managementAllowance) {
        this.managementAllowance = managementAllowance;
    }
    
    @Override
    public double calculateBonus() {
        return super.calculateBonus() + (managementAllowance * 0.5) + (teamSize * 100);
    }
    
    public void conductTeamMeeting() {
        System.out.println("Manager " + getFullName() + " is conducting a team meeting for " + teamName);
    }
    
    @Override
    public void displayEmployeeInfo() {
        super.displayEmployeeInfo();
        System.out.println("Team Name: " + teamName);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Management Allowance: $" + managementAllowance);
        System.out.println("Total Bonus: $" + calculateBonus());
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               ", teamName='" + teamName + '\'' +
               ", teamSize=" + teamSize +
               ", managementAllowance=" + managementAllowance +
               '}';
    }
}
