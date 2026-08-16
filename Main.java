package com.sj.empmanagmentapplication;

import java.util.Scanner;

public class Main {

    static boolean ordering = true;

    public static void menu() {
        System.out.println("\n********** Employee Management System **********");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employee by ID");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. View All Employees");
        System.out.println("6. View Employees Sorted by Salary");
        System.out.println("7. View Employees Sorted by Age");
        System.out.println("8. View Salary Statistics");
        System.out.println("9. View Department-wise Report");
        System.out.println("10. Exit");
        System.out.println("11. Export Employees to CSV");
        System.out.println("12. Import Employees from CSV");
        System.out.println("13. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        do {
            menu();
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.addEmployee();
                    break;
                case 2:
                    service.viewEmployeeById();
                    break;
                case 3:
                    service.updateEmployee();
                    break;
                case 4:
                    service.deleteEmployee();
                    break;
                case 5:
                    service.viewAllEmployees();
                    break;
                case 6:
                    service.viewEmployeesSortedBySalary();
                    break;
                case 7:
                    service.viewEmployeesSortedByAge();
                    break;
                case 8:
                    service.viewSalaryStatistics();
                    break;
                case 9:
                    service.viewDepartmentReport();
                    break;
                case 10:
                    ordering = false;
                    System.out.println("Thank you for using the application.");
                    break;
                case 11:
                    service.exportToCSV();
                    break;
                case 12:
                    service.importFromCSV();
                    break;
                case 13:
                    ordering = false;
                    System.out.println("Thank you for using the application.");
                    break;

                default:
                    System.out.println("❌ Please enter a valid option (1-8).");
            }
        } while (ordering);

        sc.close();
    }
}
