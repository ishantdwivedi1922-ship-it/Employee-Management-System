package com.ems.service;

import com.ems.model.Employee;
import com.ems.model.Manager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ManagerSalaryCalculatorTest {

    @Test
    void testCalculateTotalSalary() {
        Manager manager = new Manager(1, "John", "Smith", "john.smith@company.com", 
                                    "IT", 80000, 8, "Development", 5);
        ManagerSalaryCalculator calculator = new ManagerSalaryCalculator();
        
        double totalSalary = calculator.calculateTotalSalary(manager);
        
        assertTrue(totalSalary > 80000, "Total salary should be greater than base salary");
    }

    @Test
    void testCalculateTax() {
        Manager manager = new Manager(1, "John", "Smith", "john.smith@company.com", 
                                    "IT", 80000, 8, "Development", 5);
        ManagerSalaryCalculator calculator = new ManagerSalaryCalculator();
        
        double totalSalary = calculator.calculateTotalSalary(manager);
        double tax = calculator.calculateTax(manager);
        double expectedTax = totalSalary * 0.25;
        
        assertEquals(expectedTax, tax, 0.01, "Tax should be 25% of total salary");
    }

    @Test
    void testCalculateNetSalary() {
        Manager manager = new Manager(1, "John", "Smith", "john.smith@company.com", 
                                    "IT", 80000, 8, "Development", 5);
        ManagerSalaryCalculator calculator = new ManagerSalaryCalculator();
        
        double totalSalary = calculator.calculateTotalSalary(manager);
        double tax = calculator.calculateTax(manager);
        double netSalary = calculator.calculateNetSalary(manager);
        double expectedNetSalary = totalSalary - tax;
        
        assertEquals(expectedNetSalary, netSalary, 0.01, "Net salary should be total salary minus tax");
    }

    @Test
    void testInvalidEmployeeType() {
        Employee employee = new Employee(1, "John", "Doe", "john.doe@company.com", 
                                       "IT", 50000, 3);
        ManagerSalaryCalculator calculator = new ManagerSalaryCalculator();
        
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateTotalSalary(employee);
        });
    }
}
