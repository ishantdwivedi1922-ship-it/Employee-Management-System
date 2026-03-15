package com.ems.service;

import com.ems.model.Employee;
import com.ems.model.Developer;

public class DeveloperSalaryCalculator extends SalaryCalculator {
    
    @Override
    public double calculateTotalSalary(Employee employee) {
        if (!(employee instanceof Developer)) {
            throw new IllegalArgumentException("Employee must be a Developer");
        }
        
        Developer developer = (Developer) employee;
        return calculateBasicSalary(developer) + 
               calculateExperienceBonus(developer) + 
               calculatePerformanceBonus(developer) + 
               developer.getTechnicalAllowance();
    }
    
    @Override
    public double calculateTax(Employee employee) {
        double totalSalary = calculateTotalSalary(employee);
        return totalSalary * 0.20;
    }
    
    @Override
    public double calculateNetSalary(Employee employee) {
        return calculateTotalSalary(employee) - calculateTax(employee);
    }
    
    @Override
    protected double calculatePerformanceBonus(Employee employee) {
        Developer developer = (Developer) employee;
        double baseBonus = super.calculatePerformanceBonus(employee);
        double projectBonus = developer.getProjectsCompleted() * 100;
        return baseBonus + projectBonus;
    }
}
