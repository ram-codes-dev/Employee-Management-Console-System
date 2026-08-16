package com.sj.empmanagmentapplication;
import java.util.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

public class EmployeeService {
    private Set<Employee> employeeSet = new HashSet<>();
    private Scanner sc = new Scanner(System.in);
    private final String filePath = "employees.dat";

    public EmployeeService() {
        loadEmployeesFromFile();
    }

    // 1. View all employees
    public void viewAllEmployees() {
        if (employeeSet.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        employeeSet.forEach(System.out::println);
    }

    // 2. View employee by ID
    public void viewEmployeeById() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Employee emp : employeeSet) {
            if (emp.getId() == id) {
                System.out.println(emp);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    // 3. Add a new employee
    public void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, age, designation, department, salary);
        employeeSet.add(emp);
        saveEmployeesToFile();

        System.out.println("Employee added successfully:\n" + emp);
    }

    // 4. Update existing employee
    public void updateEmployee() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Employee emp : employeeSet) {
            if (emp.getId() == id) {
                System.out.print("Enter new Name: ");
                String name = sc.nextLine();

                System.out.print("Enter new Salary: ");
                double salary = sc.nextDouble();

                emp.setName(name);
                emp.setSalary(salary);

                System.out.println("Updated employee details:\n" + emp);
                found = true;
                saveEmployeesToFile();
                break;
            }
        }

        if (!found) {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    // 5. Delete employee by ID
    public void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Employee toRemove = null;
        for (Employee emp : employeeSet) {
            if (emp.getId() == id) {
                toRemove = emp;
                break;
            }
        }

        if (toRemove != null) {
            employeeSet.remove(toRemove);
            saveEmployeesToFile();
            System.out.println("Employee removed successfully.");
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    // 6. View employees sorted by salary
    public void viewEmployeesSortedBySalary() {
        if (employeeSet.isEmpty()) {
            System.out.println("No employees to sort.");
            return;
        }

        List<Employee> sortedList = new ArrayList<>(employeeSet);
        sortedList.sort(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("Employees sorted by salary:");
        sortedList.forEach(System.out::println);
    }

    // 7. View employees sorted by age
    public void viewEmployeesSortedByAge() {
        if (employeeSet.isEmpty()) {
            System.out.println("No employees to sort.");
            return;
        }

        List<Employee> sortedList = new ArrayList<>(employeeSet);
        sortedList.sort(Comparator.comparingInt(Employee::getAge));

        System.out.println("Employees sorted by age:");
        sortedList.forEach(System.out::println);
    }
 // 8. Salary statistics
    public void viewSalaryStatistics() {
        if (employeeSet.isEmpty()) {
            System.out.println("No employees to calculate statistics.");
            return;
        }

        double totalSalary = 0;
        Employee highestPaid = null;
        Employee lowestPaid = null;

        for (Employee emp : employeeSet) {
            totalSalary += emp.getSalary();

            if (highestPaid == null || emp.getSalary() > highestPaid.getSalary()) {
                highestPaid = emp;
            }

            if (lowestPaid == null || emp.getSalary() < lowestPaid.getSalary()) {
                lowestPaid = emp;
            }
        }

        double averageSalary = totalSalary / employeeSet.size();

        System.out.println("\n📊 Salary Statistics:");
        System.out.println("Total Employees: " + employeeSet.size());
        System.out.println("Average Salary: " + averageSalary);
        System.out.println("Highest Paid: " + highestPaid.getName() + " (" + highestPaid.getSalary() + ")");
        System.out.println("Lowest Paid: " + lowestPaid.getName() + " (" + lowestPaid.getSalary() + ")");
    }
 // 9. Department-wise employee count
    public void viewDepartmentReport() {
        if (employeeSet.isEmpty()) {
            System.out.println("No employees available to group by department.");
            return;
        }

        Map<String, Integer> departmentCount = new HashMap<>();

        for (Employee emp : employeeSet) {
            String dept = emp.getDepartment();
            departmentCount.put(dept, departmentCount.getOrDefault(dept, 0) + 1);
        }

        System.out.println("\n📌 Department-wise Employee Count:");
        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {
            System.out.println("Department: " + entry.getKey() + " — " + entry.getValue() + " employee(s)");
        }
    }
 // 10. Export employees to CSV
    public void exportToCSV() {
        if (employeeSet.isEmpty()) {
            System.out.println("No employee data to export.");
            return;
        }

        String fileName = "employees.csv";

        try (PrintWriter writer = new PrintWriter(new File(fileName))) {
            writer.println("ID,Name,Age,Designation,Department,Salary");

            for (Employee emp : employeeSet) {
                writer.println(emp.getId() + "," + emp.getName() + "," + emp.getAge() + "," +
                        emp.getDesignation() + "," + emp.getDepartment() + "," + emp.getSalary());
            }

            System.out.println("✔️ Data exported successfully to '" + fileName + "'");
        } catch (IOException e) {
            System.out.println("❌ Failed to export data: " + e.getMessage());
        }
    }
 // 11. Import employees from CSV
    public void importFromCSV() {
        String fileName = "employees.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; // skip header
                    continue;
                }

                String[] data = line.split(",");
                if (data.length != 6) continue;

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String designation = data[3];
                String department = data[4];
                double salary = Double.parseDouble(data[5]);

                employeeSet.add(new Employee(id, name, age, designation, department, salary));
            }

            saveEmployeesToFile(); // Save after import
            System.out.println("✔️ Employees imported from CSV successfully.");
        } catch (IOException e) {
            System.out.println("❌ Error importing CSV: " + e.getMessage());
        }
    }

    // Load employees from file
    @SuppressWarnings("unchecked")
    private void loadEmployeesFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            employeeSet = (HashSet<Employee>) ois.readObject();
            System.out.println("✔️ Employee data loaded from file.");
        } catch (Exception e) {
            System.out.println("⚠️ No existing employee data found. Starting fresh.");
            employeeSet = new HashSet<>();
        }
    }

    // Save employees to file
    private void saveEmployeesToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(employeeSet);
        } catch (IOException e) {
            System.out.println("❌ Error saving employee data: " + e.getMessage());
        }
    }
}
