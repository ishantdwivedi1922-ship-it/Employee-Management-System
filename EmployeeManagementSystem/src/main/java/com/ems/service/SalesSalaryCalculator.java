package com.ems.service;

import com.ems.model.Employee;
import com.ems.model.SalesRepresentative;

public class SalesSalaryCalculator extends SalaryCalculator {
    
    @Override
    public double calculateTotalSalary(Employee employee) {
        if (!(employee instanceof SalesRepresentative)) {
            throw new IllegalArgumentException("Employee must be a Sales Representative");
        }
        
        SalesRepresentative salesRep = (SalesRepresentative) employee;
        return calculateBasicSalary(salesRep) + 
               calculateExperienceBonus(salesRep) + 
               calculatePerformanceBonus(salesRep) + 
               salesRep.calculateCommission();
    }
    
    @Override
    public double calculateTax(Employee employee) {
        double totalSalary = calculateTotalSalary(employee);
        return totalSalary * 0.18;
    }
    
    @Override
    public double calculateNetSalary(Employee employee) {
        return calculateTotalSalary(employee) - calculateTax(employee);
    }
    
    @Override
    protected double calculatePerformanceBonus(Employee employee) {
        SalesRepresentative salesRep = (SalesRepresentative) employee;
        double baseBonus = super.calculatePerformanceBonus(employee);
        double performanceBonus = 0;
        double performancePercentage = salesRep.getSalesPerformance();
        
        if (performancePercentage >= 120) {
            performanceBonus = employee.getBaseSalary() * 0.25;
        } else if (performancePercentage >= 100) {
            performanceBonus = employee.getBaseSalary() * 0.15;
        } else if (performancePercentage >= 80) {
            performanceBonus = employee.getBaseSalary() * 0.10;
        }
        
        return baseBonus + performanceBonus;
    }
}
