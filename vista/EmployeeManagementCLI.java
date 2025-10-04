package vista;

import modelo.Employee;
import proceso.EmployeeOperations;
import java.util.Scanner;

public class EmployeeManagementCLI {
    private final EmployeeOperations operations = new EmployeeOperations();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\nEmployee Management System:");
            System.out.println("1. Add Employee");
            System.out.println("2. Print Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. Sort Employees by Salary");
            System.out.println("6. Update Salary");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> operations.printEmployees();
                case 3 -> searchEmployee();
                case 4 -> removeEmployee();
                case 5 -> operations.sortEmployeesBySalary();
                case 6 -> updateSalary();
                case 7 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addEmployee() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Position: ");
        String position = scanner.nextLine().trim();
        System.out.print("Enter Salary: ");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid salary. Operation cancelled.");
            return;
        }

        Employee employee = new Employee(name, id, position, salary);
        operations.addEmployee(employee);
    }

    private void searchEmployee() {
        System.out.print("Enter ID to search: ");
        String id = scanner.nextLine().trim();
        Employee e = operations.searchEmployee(id);
        System.out.println(e != null ? "Employee found: " + e : "Employee not found.");
    }

    private void removeEmployee() {
        System.out.print("Enter ID to remove: ");
        String id = scanner.nextLine().trim();
        boolean removed = operations.removeEmployee(id);
        System.out.println(removed ? "Employee removed successfully." : "Employee not found.");
    }

    private void updateSalary() {
        System.out.print("Enter ID to update salary: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter new salary: ");
        double newSalary;
        try {
            newSalary = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid salary. Operation cancelled.");
            return;
        }
        boolean ok = operations.updateSalary(id, newSalary);
        System.out.println(ok ? "Salary updated." : "Employee not found.");
    }
}
