package com.ems.service;

import com.ems.model.Employee;
import com.ems.model.Manager;
import com.ems.model.Developer;
import com.ems.model.SalesRepresentative;

public class ManagerSalaryCalculator extends SalaryCalculator {
    
    @Override
    public double calculateTotalSalary(Employee employee) {
        if (!(employee instanceof Manager)) {
            throw new IllegalArgumentException("Employee must be a Manager");
        }
        
        Manager manager = (Manager) employee;
        return calculateBasicSalary(manager) + 
               calculateExperienceBonus(manager) + 
               calculatePerformanceBonus(manager) + 
               manager.getManagementAllowance();
    }
    
    @Override
    public double calculateTax(Employee employee) {
        double totalSalary = calculateTotalSalary(employee);
        return totalSalary * 0.25;
    }
    
    @Override
    public double calculateNetSalary(Employee employee) {
        return calculateTotalSalary(employee) - calculateTax(employee);
    }
    
    @Override
    protected double calculatePerformanceBonus(Employee employee) {
        Manager manager = (Manager) employee;
        double baseBonus = super.calculatePerformanceBonus(employee);
        double teamBonus = manager.getTeamSize() * 50;
        return baseBonus + teamBonus;
    }
}
