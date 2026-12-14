package inheritance;

import lombok.Getter;

@Getter
public class Intern extends Employee {
    private final int monthsInterned;

    public Intern(String name, double baseSalary, int monthsInterned) {
        super(name, baseSalary);
        this.monthsInterned = monthsInterned;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 0.5;
    }

    @Override
    protected String getRole() {
        return "Intern";
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Months: " + monthsInterned;
    }
}
