package Overriding;
class Employee {

    int employeeId;
    String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    protected double calculateSalary() {
        return 0;
    }
}

// Permanent Employee
class PermanentEmployee extends Employee {

    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    protected double calculateSalary() {

        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}

// Contract Employee
class ContractEmployee extends Employee {

    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);

        workingDays = days;
        dailyWage = wage;
    }

    @Override
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

// Intern
class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

// Main Class
public class EmployeeManagement {

    public static void main(String[] args) {

        Employee emp;

        emp = new PermanentEmployee(101, "Harry", 30000);

        System.out.println("Permanent Employee Salary: "
                           + emp.calculateSalary());

        emp = new ContractEmployee(102, "John", 20, 1000);

        System.out.println("Contract Employee Salary: "
                           + emp.calculateSalary());

        emp = new Intern(103, "Arun");

        System.out.println("Intern Salary: "
                           + emp.calculateSalary());
    }
}