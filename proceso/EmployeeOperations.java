package proceso;

import modelo.Employee;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeOperations {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("Employee added: " + employee);
    }

    public void printEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees registered.");
        } else {
            for (Employee e : employees) System.out.println(e);
        }
    }

    public Employee searchEmployee(String id) {
        for (Employee e : employees) {
            if (e.getId().equalsIgnoreCase(id)) return e;
        }
        return null;
    }

    public boolean removeEmployee(String id) {
        Employee e = searchEmployee(id);
        if (e != null) {
            employees.remove(e);
            System.out.println("Employee removed: " + e);
            return true;
        }
        return false;
    }

    public void sortEmployeesBySalary() {
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Employees sorted by salary.");
    }

    // Métodos extra recomendados: actualizar empleado, obtener lista (para pruebas o GUI)
    public boolean updateSalary(String id, double newSalary) {
        Employee e = searchEmployee(id);
        if (e != null) {
            e.setSalary(newSalary);
            return true;
        }
        return false;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees); // copia para evitar modificación externa
    }
}
