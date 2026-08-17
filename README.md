# Employee Management Console System

## 📌 Project Overview

The **Employee Management Console System** is a Java-based console application designed to manage employee information efficiently.

The application provides a menu-driven interface through which users can:

* Add employees
* Search employees by ID
* Update employee information
* Delete employees
* View all employees
* Sort employees by salary
* Sort employees by age
* Calculate salary statistics
* Generate department-wise employee reports
* Export employee data to CSV
* Import employee data from CSV
* Store employee data permanently using Java serialization

This project demonstrates important **Core Java concepts**, including Object-Oriented Programming, Collections, File Handling, Serialization, Exception Handling, Sorting, and CSV processing.

---

# 🎯 Project Objectives

The main objectives of this project are:

1. To develop an employee management application using Java.
2. To implement CRUD operations.
3. To store employee information using Java Collections.
4. To provide permanent data storage using serialization.
5. To implement employee sorting based on salary and age.
6. To generate salary and department reports.
7. To support CSV data import and export.
8. To demonstrate practical usage of Object-Oriented Programming.

---

# 🛠️ Technologies Used

| Technology       | Purpose                        |
| ---------------- | ------------------------------ |
| Java             | Main programming language      |
| Java Collections | Employee data management       |
| HashSet          | Store employee objects         |
| ArrayList        | Temporary sorted employee list |
| HashMap          | Department-wise employee count |
| Serialization    | Persistent employee storage    |
| CSV              | Data import/export             |
| Scanner          | Console input                  |
| Eclipse          | Development environment        |

---

# 📂 Project Structure

```text
Employee-Management-Console-System/
│
├── Employee.java
├── EmployeeService.java
├── Main.java
├── .classpath
└── .project
```

### Employee.java

This class represents an employee.

Employee information contains:

* Employee ID
* Employee Name
* Age
* Designation
* Department
* Salary

The class implements `Serializable`, allowing employee objects to be stored in a file.

---

### EmployeeService.java

This is the main service class of the application.

It contains the business operations for:

```text
1. Add Employee
2. View Employee
3. Update Employee
4. Delete Employee
5. View All Employees
6. Sort by Salary
7. Sort by Age
8. Salary Statistics
9. Department Report
10. Export CSV
11. Import CSV
12. Save Employee Data
13. Load Employee Data
```

---

### Main.java

`Main.java` contains the `main()` method and provides the menu-driven console interface.

The user selects an option from the menu, and the corresponding method in `EmployeeService` is executed.

---

# 🔄 Application Flow

```text
             START
               │
               ▼
      EmployeeService
               │
               ▼
     Load employees.dat
               │
               ▼
        Display Menu
               │
       ┌───────┴────────┐
       ▼                ▼
   User Choice      Exit
       │
       ▼
 Employee Service
       │
 ┌─────┼──────────────────────┐
 │     │       │              │
 ▼     ▼       ▼              ▼
Add   View   Update         Delete
 │     │       │              │
 └─────┴───────┴──────────────┘
               │
               ▼
        Save employees.dat
               │
               ▼
          Display Result
               │
               ▼
          Return to Menu
```

---

# ⚙️ Main Features

## 1. Add Employee

The user enters:

```text
Employee ID
Name
Age
Designation
Department
Salary
```

Example:

```text
Enter ID: 101
Enter Name: Rahul
Enter Age: 25
Enter Designation: Software Engineer
Enter Department: IT
Enter Salary: 45000
```

Output:

```text
Employee added successfully:
Employee [id=101, name=Rahul, age=25,
designation=Software Engineer, department=IT, salary=45000.0]
```

The employee is added to the `HashSet` and saved to `employees.dat`.

---

# 2. View Employee by ID

The user enters an employee ID.

Example:

```text
Enter ID to search: 101
```

Output:

```text
Employee [id=101, name=Rahul, age=25,
designation=Software Engineer, department=IT, salary=45000.0]
```

If the employee does not exist:

```text
Employee with ID 999 not found.
```

---

# 3. Update Employee

The application searches for an employee using ID.

The current implementation allows the user to update:

* Name
* Salary

Example:

```text
Enter ID to update: 101
Enter new Name: Rahul Kumar
Enter new Salary: 50000
```

Output:

```text
Updated employee details:
Employee [id=101, name=Rahul Kumar, age=25,
designation=Software Engineer, department=IT, salary=50000.0]
```

---

# 4. Delete Employee

The user provides an employee ID.

Example:

```text
Enter ID to delete: 101
```

Output:

```text
Employee removed successfully.
```

The employee is removed from the `HashSet` and the updated data is saved.

---

# 5. View All Employees

The application displays all employees currently stored in the system.

Example:

```text
Employee [id=101, name=Rahul, age=25,
designation=Software Engineer, department=IT, salary=45000.0]

Employee [id=102, name=Priya, age=28,
designation=Manager, department=HR, salary=65000.0]
```

---

# 6. Sort Employees by Salary

The application creates an `ArrayList` from the employee `HashSet` and sorts it using:

```java
Comparator.comparingDouble(Employee::getSalary)
```

Example output:

```text
Employees sorted by salary:

Employee [id=101, name=Rahul, salary=45000.0]

Employee [id=102, name=Priya, salary=65000.0]

Employee [id=103, name=Arun, salary=80000.0]
```

The employees are displayed from lowest salary to highest salary.

---

# 7. Sort Employees by Age

Employees can also be sorted based on age.

The program uses:

```java
Comparator.comparingInt(Employee::getAge)
```

Example:

```text
Employees sorted by age:

Employee [id=101, name=Rahul, age=25, ...]

Employee [id=103, name=Arun, age=27, ...]

Employee [id=102, name=Priya, age=28, ...]
```

---

# 8. Salary Statistics

The system calculates:

* Total employees
* Average salary
* Highest-paid employee
* Lowest-paid employee

Example:

```text
📊 Salary Statistics:

Total Employees: 3
Average Salary: 63333.33
Highest Paid: Arun (80000.0)
Lowest Paid: Rahul (45000.0)
```

### Average Salary Formula

```text
Average Salary =
Total Salary / Number of Employees
```

---

# 9. Department-wise Employee Report

The system groups employees according to their departments using a `HashMap`.

Example:

```text
📌 Department-wise Employee Count:

Department: IT — 3 employee(s)
Department: HR — 2 employee(s)
Department: Finance — 1 employee(s)
```

The logic uses:

```java
departmentCount.put(
    dept,
    departmentCount.getOrDefault(dept, 0) + 1
);
```

---

# 10. Export Employees to CSV

The application creates:

```text
employees.csv
```

The CSV contains:

```text
ID,Name,Age,Designation,Department,Salary
101,Rahul,25,Software Engineer,IT,45000.0
102,Priya,28,Manager,HR,65000.0
103,Arun,27,Developer,IT,80000.0
```

This allows employee data to be opened in applications such as Microsoft Excel.

---

# 11. Import Employees from CSV

The application reads:

```text
employees.csv
```

It skips the header and converts each row into an `Employee` object.

Example:

```text
✔️ Employees imported from CSV successfully.
```

After importing, the employee data is also saved to the serialized data file.

---

# 💾 Data Persistence

The application uses Java Serialization to save employee data.

The file used is:

```text
employees.dat
```

The program writes employee objects using:

```java
ObjectOutputStream
```

and reads them using:

```java
ObjectInputStream
```

### Save process

```text
Employee HashSet
      ↓
ObjectOutputStream
      ↓
employees.dat
```

### Load process

```text
employees.dat
      ↓
ObjectInputStream
      ↓
Employee HashSet
```

Therefore, employee information can remain available even after the application is closed.

---

# 🧱 Object-Oriented Programming Concepts Used

## Encapsulation

Employee attributes are declared as private:

```java
private int id;
private String name;
private int age;
private String designation;
private String department;
private double salary;
```

Access is provided using getters and setters.

---

## Constructor

The `Employee` constructor initializes employee information:

```java
public Employee(
    int id,
    String name,
    int age,
    String designation,
    String department,
    double salary
)
```

---

## Inheritance

There is no explicit inheritance hierarchy in this project.

However, the classes use standard Java library classes such as `HashSet`, `ArrayList`, and `Scanner`.

---

## Polymorphism

The project demonstrates method behavior through Java APIs and overrides `toString()` in the `Employee` class.

```java
@Override
public String toString()
```

---

# 📦 Java Collections Used

### HashSet

```java
Set<Employee> employeeSet = new HashSet<>();
```

Used to store employee objects.

### ArrayList

Used when creating a sortable list:

```java
List<Employee> sortedList =
    new ArrayList<>(employeeSet);
```

### HashMap

Used for department-wise counting:

```java
Map<String, Integer> departmentCount =
    new HashMap<>();
```

---

# 🖥️ Sample Application Output

When the application starts:

```text
⚠️ No existing employee data found. Starting fresh.

********** Employee Management System **********
1. Add Employee
2. View Employee by ID
3. Update Employee
4. Delete Employee
5. View All Employees
6. View Employees Sorted by Salary
7. View Employees Sorted by Age
8. View Salary Statistics
9. View Department-wise Report
10. Exit
11. Export Employees to CSV
12. Import Employees from CSV
13. Exit

Enter your choice:
```

### Sample Add Employee Output

```text
Enter your choice: 1

Enter ID: 101
Enter Name: Rahul
Enter Age: 25
Enter Designation: Software Engineer
Enter Department: IT
Enter Salary: 45000

Employee added successfully:
Employee [id=101, name=Rahul, age=25,
designation=Software Engineer, department=IT, salary=45000.0]
```

### Sample View Output

```text
Enter your choice: 5

Employee [id=101, name=Rahul, age=25,
designation=Software Engineer, department=IT, salary=45000.0]
```

### Sample Statistics Output

```text
📊 Salary Statistics:

Total Employees: 3
Average Salary: 63333.33
Highest Paid: Arun (80000.0)
Lowest Paid: Rahul (45000.0)
```

### Sample Department Report

```text
📌 Department-wise Employee Count:

Department: IT — 2 employee(s)
Department: HR — 1 employee(s)
```

---

# ▶️ How to Run the Project

## Requirements

Install:

* Java JDK 8 or above
* Eclipse / IntelliJ IDEA / VS Code
* Git (optional)

Check Java installation:

```bash
java -version
```

Check compiler:

```bash
javac -version
```

---

## Run Using Eclipse

1. Open Eclipse.
2. Select **File → Import**.
3. Import the Java project.
4. Open `Main.java`.
5. Right-click `Main.java`.
6. Select **Run As → Java Application**.

---

## Run Using Command Line

Open the project directory.

Compile:

```bash
javac -d . Employee.java EmployeeService.java Main.java
```

Run:

```bash
java com.sj.empmanagmentapplication.Main
```

---

# 🔐 Data Files

The application automatically creates:

```text
employees.dat
```

when employee information is saved.

When CSV export is performed:

```text
employees.csv
```

is created.

These files contain application data and may be generated during execution.

---

# 📊 Project Architecture

```text
                 Main.java
                     │
                     ▼
          EmployeeService.java
                     │
          ┌──────────┼───────────┐
          ▼          ▼           ▼
       Employee   File Storage   CSV
       Objects    employees.dat  Import/Export
          │
          ▼
      HashSet<Employee>
          │
    ┌─────┼──────┐
    ▼     ▼      ▼
  Search Sort   Reports
```

---

# 🚀 Future Enhancements

The project can be improved by adding:

1. MySQL database integration
2. JDBC connectivity
3. Login and authentication
4. Admin and employee roles
5. Graphical User Interface
6. Java Swing or JavaFX interface
7. Spring Boot REST API
8. Web-based frontend
9. Employee attendance management
10. Leave management
11. Employee performance tracking
12. Salary/payroll management
13. Input validation
14. Duplicate employee ID validation
15. Advanced search and filtering
16. PDF report generation
17. Excel export
18. Database backup and restore

---

# ⚠️ Current Project Improvements

The current code works as a basic console application, but the following improvements are recommended:

### 1. Duplicate Employee IDs

`HashSet<Employee>` does not automatically prevent duplicate IDs because `Employee` does not override `equals()` and `hashCode()`.

A better design would validate the ID before adding an employee.

### 2. Menu Options 10 and 13

Both options currently exit the application.

The menu could be simplified to have only one Exit option.

### 3. Input Validation

The program currently assumes the user enters valid numeric input.

For example:

```text
Enter Age:
```

If the user enters text instead of a number, the program can throw an exception.

Input validation should be added.

### 4. CSV Handling

The current CSV implementation uses:

```java
line.split(",")
```

Names or departments containing commas could cause incorrect parsing.

A CSV library or proper CSV escaping would make this more robust.

### 5. Security

Serialized Java objects should only be loaded from trusted sources because Java serialization can introduce security risks when handling untrusted files.

---

# 🎓 Learning Outcomes

After completing this project, a student can understand:

* Core Java
* Classes and Objects
* Encapsulation
* Constructors
* Getters and Setters
* Collections Framework
* HashSet
* ArrayList
* HashMap
* Comparator
* File Handling
* Serialization
* Exception Handling
* CSV Processing
* CRUD Operations
* Console-based application development

---

# 👨‍💻 Project Type

**Project:** Employee Management Console System

**Language:** Java

**Application Type:** Console-Based Application

**Domain:** Employee Management / Human Resource Management

**Storage:** File-based persistence

**Data Format:** Java Serialization and CSV

---

# 📌 Conclusion

The Employee Management Console System is a practical Java application that demonstrates how employee information can be created, viewed, updated, deleted, searched, sorted, analyzed, imported, exported, and permanently stored.

The project provides a strong foundation for learning Core Java and can be extended into a complete **database-driven Employee Management System** using technologies such as **MySQL, JDBC, Spring Boot, REST API, and a web frontend**.
