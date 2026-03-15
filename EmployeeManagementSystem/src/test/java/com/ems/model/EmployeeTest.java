package com.ems.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void testEmployeeCreation() {
        Employee employee = new Employee(1, "John", "Doe", "john.doe@company.com", 
                                       "IT", 50000, 3);
        
        assertEquals(1, employee.getEmployeeId());
        assertEquals("John", employee.getFirstName());
        assertEquals("Doe", employee.getLastName());
        assertEquals("john.doe@company.com", employee.getEmail());
        assertEquals("IT", employee.getDepartment());
        assertEquals(50000, employee.getBaseSalary());
        assertEquals(3, employee.getYearsOfExperience());
    }

    @Test
    void testGetFullName() {
        Employee employee = new Employee(1, "John", "Doe", "john.doe@company.com", 
                                       "IT", 50000, 3);
        assertEquals("John Doe", employee.getFullName());
    }

    @Test
    void testCalculateBonus() {
        Employee employee = new Employee(1, "John", "Doe", "john.doe@company.com", 
                                       "IT", 50000, 3);
        double expectedBonus = 50000 * 0.1 * 3; // 15000
        assertEquals(expectedBonus, employee.calculateBonus());
    }

    @Test
    void testSettersAndGetters() {
        Employee employee = new Employee();
        employee.setEmployeeId(2);
        employee.setFirstName("Jane");
        employee.setLastName("Smith");
        employee.setEmail("jane.smith@company.com");
        employee.setDepartment("HR");
        employee.setBaseSalary(60000);
        employee.setYearsOfExperience(5);
        
        assertEquals(2, employee.getEmployeeId());
        assertEquals("Jane", employee.getFirstName());
        assertEquals("Smith", employee.getLastName());
        assertEquals("jane.smith@company.com", employee.getEmail());
        assertEquals("HR", employee.getDepartment());
        assertEquals(60000, employee.getBaseSalary());
        assertEquals(5, employee.getYearsOfExperience());
    }
}
