# Employee Management System

A Java-based Employee Management System that demonstrates Object-Oriented Programming (OOPS) concepts including Encapsulation, Inheritance, Polymorphism, and Data Abstraction.

## Project Structure

```
EmployeeManagementSystem/
├── src/
│   └── com/
│       └── ems/
│           ├── model/
│           │   ├── Employee.java
│           │   ├── Manager.java
│           │   ├── Developer.java
│           │   └── SalesRepresentative.java
│           ├── service/
│           │   ├── SalaryCalculator.java
│           │   ├── ManagerSalaryCalculator.java
│           │   ├── DeveloperSalaryCalculator.java
│           │   └── SalesSalaryCalculator.java
│           └── main/
│               └── EmployeeManagementSystem.java
└── README.md
```

## OOPS Concepts Demonstrated

### 1. Encapsulation
- All fields in classes are declared as `private`
- Public getter and setter methods provide controlled access
- Data hiding prevents direct manipulation of internal state

### 2. Inheritance
- `Manager`, `Developer`, and `SalesRepresentative` classes extend the base `Employee` class
- Child classes inherit properties and methods from parent class
- Method overriding allows specialized behavior

### 3. Polymorphism
- Different salary calculators for different employee types
- Method overriding in employee classes
- Dynamic method dispatch based on object type

### 4. Data Abstraction
- `SalaryCalculator` is an abstract class
- Concrete implementations hide complex salary calculation logic
- Interface provides simplified view of functionality

## Classes Description

### Model Classes

#### Employee (Base Class)
- Encapsulates basic employee information
- Private fields: employeeId, firstName, lastName, email, department, baseSalary, yearsOfExperience
- Methods: getters/setters, calculateBonus(), displayEmployeeInfo()

#### Manager
- Extends Employee class
- Additional properties: teamName, teamSize, managementAllowance
- Specialized methods: conductTeamMeeting()

#### Developer
- Extends Employee class
- Additional properties: programmingLanguage, skillLevel, projectsCompleted, technicalAllowance
- Specialized methods: writeCode()

#### SalesRepresentative
- Extends Employee class
- Additional properties: region, salesTarget, actualSales, commissionRate
- Specialized methods: makeSale(), calculateCommission()

### Service Classes

#### SalaryCalculator (Abstract)
- Defines salary calculation interface
- Abstract methods: calculateTotalSalary(), calculateTax(), calculateNetSalary()
- Concrete methods: generateSalarySlip()

#### ManagerSalaryCalculator
- Implements salary calculation for managers
- Includes team size bonuses and management allowances

#### DeveloperSalaryCalculator
- Implements salary calculation for developers
- Includes technical allowances and project bonuses

#### SalesSalaryCalculator
- Implements salary calculation for sales representatives
- Includes commission and performance-based bonuses

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Java compiler (javac) available in system PATH

### Compilation
```bash
cd EmployeeManagementSystem
javac -d . src/com/ems/model/*.java src/com/ems/service/*.java src/com/ems/main/*.java
```

### Execution
```bash
java com.ems.main.EmployeeManagementSystem
```

## Features

1. **Employee Management**: Add, remove, and display employee information
2. **Salary Calculation**: Different salary structures for different employee types
3. **Bonus Calculation**: Experience-based, performance-based, and role-specific bonuses
4. **Tax Calculation**: Different tax rates for different employee categories
5. **Salary Slips**: Generate detailed salary slips for all employees
6. **Polymorphic Behavior**: Different actions for different employee types

## Sample Output

The program demonstrates:
- Employee information display
- Polymorphic method calls (team meetings, coding, sales)
- Detailed salary calculations with all components
- Tax deductions and net salary computations
- OOPS concepts summary

## Extensibility

The system is designed to be easily extensible:
- Add new employee types by extending Employee class
- Create new salary calculators by extending SalaryCalculator
- Modify calculation rules without changing existing code structure
