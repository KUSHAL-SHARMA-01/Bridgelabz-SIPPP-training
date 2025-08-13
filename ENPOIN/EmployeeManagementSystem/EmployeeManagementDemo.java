// EmployeeManagementDemo.java
// Demo to show polymorphism and encapsulation

package ENPOIN.EmployeeManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManagementDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        FullTimeEmployee fte = new FullTimeEmployee(1, "Alice", 50000);
        fte.assignDepartment("Engineering");
        employees.add(fte);

        PartTimeEmployee pte = new PartTimeEmployee(2, "Bob", 200, 20);
        pte.assignDepartment("Support");
        employees.add(pte);

        for (Employee emp : employees) {
            emp.displayDetails();
            System.out.println("Calculated Salary: " + emp.calculateSalary());
            System.out.println("----------------------");
        }
    }
}
