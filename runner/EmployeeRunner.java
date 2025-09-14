package org.example.runner;

import org.example.service.EmployeeService;
import java.util.Scanner;

public class EmployeeRunner {
    EmployeeService emp = new EmployeeService();
    Scanner sc = new Scanner(System.in);

    public void start() {
        int choice;
        do {
            System.out.println("\nEmployee Management System-----");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    emp.addEmployee();
                    break;
                case 2:
                    emp.showEmployees();
                    break;
                case 3:
                    System.out.print("Enter Employee Id to Update: ");
                    int updateId = sc.nextInt();
                    emp.updateEmployee(updateId);
                    break;
                case 4:
                    System.out.print("Enter Employee Id to Delete: ");
                    int deleteId = sc.nextInt();
                    emp.deleteEmployee(deleteId);
                    break;
                case 5:
                    System.out.println("Exiting Employee Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }
}
