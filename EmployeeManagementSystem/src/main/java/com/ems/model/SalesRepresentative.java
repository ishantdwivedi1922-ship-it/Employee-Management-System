package com.ems.model;

import com.ems.service.SalaryCalculator;

public class SalesRepresentative extends Employee {
    private String region;
    private double salesTarget;
    private double actualSales;
    private double commissionRate;
    
    public SalesRepresentative() {
        super();
        this.commissionRate = 0.05;
    }
    
    public SalesRepresentative(int employeeId, String firstName, String lastName, String email, 
                               String department, double baseSalary, int yearsOfExperience,
                               String region, double salesTarget, double actualSales) {
        super(employeeId, firstName, lastName, email, department, baseSalary, yearsOfExperience);
        this.region = region;
        this.salesTarget = salesTarget;
        this.actualSales = actualSales;
        this.commissionRate = 0.05;
    }
    
    public String getRegion() {
        return region;
    }
    
    public void setRegion(String region) {
        this.region = region;
    }
    
    public double getSalesTarget() {
        return salesTarget;
    }
    
    public void setSalesTarget(double salesTarget) {
        this.salesTarget = salesTarget;
    }
    
    public double getActualSales() {
        return actualSales;
    }
    
    public void setActualSales(double actualSales) {
        this.actualSales = actualSales;
    }
    
    public double getCommissionRate() {
        return commissionRate;
    }
    
    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }
    
    public double calculateCommission() {
        return actualSales * commissionRate;
    }
    
    public double getSalesPerformance() {
        if (salesTarget == 0) return 0;
        return (actualSales / salesTarget) * 100;
    }
    
    @Override
    public double calculateBonus() {
        double performanceBonus = 0;
        double performancePercentage = getSalesPerformance();
        
        if (performancePercentage >= 100) {
            performanceBonus = getBaseSalary() * 0.3;
        } else if (performancePercentage >= 80) {
            performanceBonus = getBaseSalary() * 0.2;
        } else if (performancePercentage >= 60) {
            performanceBonus = getBaseSalary() * 0.1;
        }
        
        return super.calculateBonus() + calculateCommission() + performanceBonus;
    }
    
    public void makeSale(double amount) {
        this.actualSales += amount;
        System.out.println("Sales Rep " + getFullName() + " made a sale of $" + amount);
    }
    
    @Override
    public void displayEmployeeInfo() {
        super.displayEmployeeInfo();
        System.out.println("Region: " + region);
        System.out.println("Sales Target: $" + salesTarget);
        System.out.println("Actual Sales: $" + actualSales);
        System.out.println("Sales Performance: " + String.format("%.1f", getSalesPerformance()) + "%");
        System.out.println("Commission: $" + calculateCommission());
        System.out.println("Total Bonus: $" + calculateBonus());
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               ", region='" + region + '\'' +
               ", salesTarget=" + salesTarget +
               ", actualSales=" + actualSales +
               ", commissionRate=" + commissionRate +
               '}';
    }
}
