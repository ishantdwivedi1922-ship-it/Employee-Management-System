package com.ems.main;

import com.ems.model.Employee;
import com.ems.model.Manager;
import com.ems.model.Developer;
import com.ems.model.SalesRepresentative;
import com.ems.service.SalaryCalculator;
import com.ems.service.ManagerSalaryCalculator;
import com.ems.service.DeveloperSalaryCalculator;
import com.ems.service.SalesSalaryCalculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManagementSystem {
    
    private static final Logger logger = LoggerFactory.getLogger(EmployeeManagementSystem.class);
    private List<Employee> employees;
    
    public EmployeeManagementSystem() {
        employees = new ArrayList<>();
    }
    
    public void addEmployee(Employee employee) {
        employees.add(employee);
        logger.info("Employee added: {}", employee.getFullName());
        System.out.println("Employee added: " + employee.getFullName());
    }
    
    public void removeEmployee(int employeeId) {
        employees.removeIf(emp -> emp.getEmployeeId() == employeeId);
        logger.info("Employee with ID {} removed", employeeId);
        System.out.println("Employee with ID " + employeeId + " removed.");
    }
    
    public void displayAllEmployees() {
        System.out.println("\n=== ALL EMPLOYEES ===");
        for (Employee emp : employees) {
            System.out.println("\n" + emp.getClass().getSimpleName() + " Information:");
            emp.displayEmployeeInfo();
            System.out.println("------------------------");
        }
    }
    
    public void generateAllSalarySlips() {
        System.out.println("\n=== GENERATING ALL SALARY SLIPS ===");
        for (Employee emp : employees) {
            SalaryCalculator calculator = getSalaryCalculator(emp);
            if (calculator != null) {
                calculator.generateSalarySlip(emp);
                System.out.println();
            }
        }
    }
    
    private SalaryCalculator getSalaryCalculator(Employee employee) {
        if (employee instanceof Manager) {
            return new ManagerSalaryCalculator();
        } else if (employee instanceof Developer) {
            return new DeveloperSalaryCalculator();
        } else if (employee instanceof SalesRepresentative) {
            return new SalesSalaryCalculator();
        }
        return null;
    }
    
    public void demonstratePolymorphism() {
        System.out.println("\n=== DEMONSTRATING POLYMORPHISM ===");
        for (Employee emp : employees) {
            System.out.println("\nProcessing " + emp.getFullName() + " (" + emp.getClass().getSimpleName() + "):");
            
            if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                manager.conductTeamMeeting();
            } else if (emp instanceof Developer) {
                Developer developer = (Developer) emp;
                developer.writeCode();
            } else if (emp instanceof SalesRepresentative) {
                SalesRepresentative salesRep = (SalesRepresentative) emp;
                salesRep.makeSale(5000.0);
            }
            
            System.out.println("Bonus Calculation: $" + emp.calculateBonus());
        }
    }
    
    public static void main(String[] args) {
        logger.info("Starting Employee Management System");
        EmployeeManagementSystem ems = new EmployeeManagementSystem();
        
        Manager manager = new Manager(1, "John", "Smith", "john.smith@company.com", 
                                    "IT", 80000, 8, "Development Team", 5);
        
        Developer developer1 = new Developer(2, "Alice", "Johnson", "alice.johnson@company.com", 
                                           "IT", 65000, 4, "Java", "Senior", 12);
        
        Developer developer2 = new Developer(3, "Bob", "Wilson", "bob.wilson@company.com", 
                                           "IT", 55000, 2, "Python", "Mid", 6);
        
        SalesRepresentative salesRep1 = new SalesRepresentative(4, "Carol", "Davis", "carol.davis@company.com", 
                                                              "Sales", 45000, 3, "North Region", 100000, 120000);
        
        SalesRepresentative salesRep2 = new SalesRepresentative(5, "David", "Brown", "david.brown@company.com", 
                                                              "Sales", 40000, 1, "South Region", 80000, 75000);
        
        ems.addEmployee(manager);
        ems.addEmployee(developer1);
        ems.addEmployee(developer2);
        ems.addEmployee(salesRep1);
        ems.addEmployee(salesRep2);
        
        ems.displayAllEmployees();
        
        ems.demonstratePolymorphism();
        
        ems.generateAllSalarySlips();
        
        System.out.println("\n=== OOPS CONCEPTS DEMONSTRATED ===");
        System.out.println("1. ENCAPSULATION: All fields are private with public getters/setters");
        System.out.println("2. INHERITANCE: Manager, Developer, SalesRepresentative extend Employee");
        System.out.println("3. POLYMORPHISM: Different salary calculators and employee behaviors");
        System.out.println("4. ABSTRACTION: SalaryCalculator is abstract with concrete implementations");
        System.out.println("\nProgram completed successfully!");
        logger.info("Employee Management System execution completed");
    }
}
