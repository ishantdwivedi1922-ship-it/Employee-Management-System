# Employee Management System - Build Instructions

## Dependencies Added

The project now includes the following Maven dependencies:

### Core Dependencies
- **JUnit 5** (v5.9.2) - Testing framework
- **Mockito** (v5.1.1) - Mocking framework for unit tests
- **Lombok** (v1.18.26) - Reduces boilerplate code (optional)
- **Apache Commons Lang** (v3.12.0) - Utility functions
- **SLF4J + Logback** - Logging framework

### Build Plugins
- **Maven Compiler Plugin** - Java compilation
- **Maven Surefire Plugin** - Test execution
- **Maven Exec Plugin** - Run main class
- **Maven Shade Plugin** - Create executable JAR

## How to Download Dependencies

### Using Maven (Recommended)

1. **Install Maven** (if not already installed):
   ```bash
   # Download Maven from https://maven.apache.org/download.cgi
   # Or use package manager:
   # Windows: choco install maven
   # Mac: brew install maven
   ```

2. **Navigate to project directory**:
   ```bash
   cd "C:\Users\Ishant Dwivedi\CascadeProjects\EmployeeManagementSystem"
   ```

3. **Download dependencies**:
   ```bash
   mvn clean install
   ```
   This will automatically download all dependencies and compile the project.

4. **Run the application**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.ems.main.EmployeeManagementSystem"
   ```

5. **Run tests**:
   ```bash
   mvn test
   ```

6. **Create executable JAR**:
   ```bash
   mvn package
   # Run the JAR:
   java -jar target/employee-management-system-1.0.0.jar
   ```

### Manual Download (Alternative)

If you prefer not to use Maven, you can download JAR files manually:

1. **JUnit 5**: https://repo1.maven.org/maven2/org/junit/jupiter/junit-jupiter/5.9.2/
2. **Mockito**: https://repo1.maven.org/maven2/org/mockito/mockito-core/5.1.1/
3. **Lombok**: https://repo1.maven.org/maven2/org/projectlombok/lombok/1.18.26/
4. **Commons Lang**: https://repo1.maven.org/maven2/org/apache/commons/commons-lang3/3.12.0/
5. **SLF4J**: https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.7/
6. **Logback**: https://repo1.maven.org/maven2/ch/qos/logback/logback-classic/1.4.7/

Place all JAR files in a `lib` folder and add them to your classpath.

## Project Structure After Dependencies

```
EmployeeManagementSystem/
├── pom.xml                          # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/com/ems/           # Source code
│   │   └── resources/
│   │       └── logback.xml         # Logging configuration
│   └── test/
│       └── java/com/ems/           # Unit tests
├── target/                          # Build output (created by Maven)
├── logs/                           # Log files (created at runtime)
└── README.md
```

## Features Added with Dependencies

1. **Unit Testing**: JUnit tests for core functionality
2. **Logging**: Structured logging with SLF4J/Logback
3. **Utility Functions**: Apache Commons Lang for common operations
4. **Reduced Boilerplate**: Lombok annotations (if enabled)
5. **Mocking**: Mockito for advanced testing scenarios

## IDE Integration

### IntelliJ IDEA
1. File → Open → Select project folder
2. IDE will detect Maven and ask to import
3. Dependencies will be downloaded automatically

### Eclipse
1. File → Import → Existing Maven Projects
2. Select project folder
3. Right-click project → Run As → Maven Install

### VS Code
1. Install "Extension Pack for Java"
2. Open project folder
3. Command Palette → "Java: Import Project"

The project is now ready with all necessary dependencies and can be built/run using standard Maven commands.
