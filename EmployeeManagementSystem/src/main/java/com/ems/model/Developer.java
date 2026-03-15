package com.ems.model;

import com.ems.service.SalaryCalculator;

public class Developer extends Employee {
    private String programmingLanguage;
    private String skillLevel;
    private int projectsCompleted;
    private double technicalAllowance;
    
    public Developer() {
        super();
    }
    
    public Developer(int employeeId, String firstName, String lastName, String email, 
                     String department, double baseSalary, int yearsOfExperience,
                     String programmingLanguage, String skillLevel, int projectsCompleted) {
        super(employeeId, firstName, lastName, email, department, baseSalary, yearsOfExperience);
        this.programmingLanguage = programmingLanguage;
        this.skillLevel = skillLevel;
        this.projectsCompleted = projectsCompleted;
        setTechnicalAllowance();
    }
    
    public String getProgrammingLanguage() {
        return programmingLanguage;
    }
    
    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }
    
    public String getSkillLevel() {
        return skillLevel;
    }
    
    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
        setTechnicalAllowance();
    }
    
    public int getProjectsCompleted() {
        return projectsCompleted;
    }
    
    public void setProjectsCompleted(int projectsCompleted) {
        this.projectsCompleted = projectsCompleted;
    }
    
    public double getTechnicalAllowance() {
        return technicalAllowance;
    }
    
    private void setTechnicalAllowance() {
        double baseAllowance = getBaseSalary() * 0.15;
        double skillBonus = 0;
        
        switch(skillLevel.toLowerCase()) {
            case "junior":
                skillBonus = baseAllowance * 0.5;
                break;
            case "mid":
                skillBonus = baseAllowance * 0.8;
                break;
            case "senior":
                skillBonus = baseAllowance * 1.2;
                break;
            case "lead":
                skillBonus = baseAllowance * 1.5;
                break;
        }
        
        this.technicalAllowance = baseAllowance + skillBonus;
    }
    
    @Override
    public double calculateBonus() {
        return super.calculateBonus() + (projectsCompleted * 200) + technicalAllowance;
    }
    
    public void writeCode() {
        System.out.println("Developer " + getFullName() + " is writing code in " + programmingLanguage);
    }
    
    @Override
    public void displayEmployeeInfo() {
        super.displayEmployeeInfo();
        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Projects Completed: " + projectsCompleted);
        System.out.println("Technical Allowance: $" + technicalAllowance);
        System.out.println("Total Bonus: $" + calculateBonus());
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               ", programmingLanguage='" + programmingLanguage + '\'' +
               ", skillLevel='" + skillLevel + '\'' +
               ", projectsCompleted=" + projectsCompleted +
               ", technicalAllowance=" + technicalAllowance +
               '}';
    }
}
