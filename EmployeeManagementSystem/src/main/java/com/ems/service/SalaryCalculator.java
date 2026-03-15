package com.ems.service;

import com.ems.model.Employee;

public abstract class SalaryCalculator {
    
    public abstract double calculateTotalSalary(Employee employee);
    
    public abstract double calculateTax(Employee employee);
    
    public abstract double calculateNetSalary(Employee employee);
    
    protected double calculateBasicSalary(Employee employee) {
        return employee.getBaseSalary();
    }
    
    protected double calculateExperienceBonus(Employee employee) {
        return employee.getBaseSalary() * 0.05 * employee.getYearsOfExperience();
    }
    
    protected double calculatePerformanceBonus(Employee employee) {
        return employee.getBaseSalary() * 0.15;
    }
    
    public void generateSalarySlip(Employee employee) {
        System.out.println("=================================");
        System.out.println("      SALARY SLIP");
        System.out.println("=================================");
        System.out.println("Employee Name: " + employee.getFullName());
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Department: " + employee.getDepartment());
        System.out.println("---------------------------------");
        System.out.println("Basic Salary: $" + String.format("%.2f", calculateBasicSalary(employee)));
        System.out.println("Experience Bonus: $" + String.format("%.2f", calculateExperienceBonus(employee)));
        System.out.println("Performance Bonus: $" + String.format("%.2f", calculatePerformanceBonus(employee)));
        System.out.println("Total Salary: $" + String.format("%.2f", calculateTotalSalary(employee)));
        System.out.println("Tax Deduction: $" + String.format("%.2f", calculateTax(employee)));
        System.out.println("Net Salary: $" + String.format("%.2f", calculateNetSalary(employee)));
        System.out.println("=================================");
    }
}
