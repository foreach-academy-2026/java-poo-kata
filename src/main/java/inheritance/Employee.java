package inheritance;

import lombok.Getter;

@Getter
public class Employee {
    private final String name;
    private final double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    protected String getRole() {
        return "Employee";
    }

    public String getDetails() {
        // calculateSalary() et getRole() sont résolues dynamiquement (polymorphisme)
        return name + " (" + getRole() + ") - Salary: " + calculateSalary();
    }
}
