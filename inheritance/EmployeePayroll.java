
class Employee {
    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        id = 0;
        name = "Not Available";
        basicSalary = 0;
    }

    // Display employee details
    void display() {
        System.out.println("ID = " + id);
        System.out.println("Name = " + name);
        System.out.println("Basic Salary = " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    // Calculate total salary
    double calculateSalary() {
        return basicSalary +
               (basicSalary * bonusPercentage / 100);
    }

    // Display all details
    void displayDetails() {
        display();
        System.out.println("Bonus Percentage = " + bonusPercentage + "%");
        System.out.println("Team Size = " + teamSize);
        System.out.println("Total Salary = " + calculateSalary());
        System.out.println("----------------------");
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        // Manager with full details
        Manager m1 = new Manager();

        m1.id = 101;
        m1.name = "Harry";
        m1.basicSalary = 50000;
        m1.bonusPercentage = 20;
        m1.teamSize = 8;

        // Manager registered without details
        Manager m2 = new Manager();

        // Filling details later
        m2.id = 102;
        m2.name = "John";
        m2.basicSalary = 40000;
        m2.bonusPercentage = 10;
        m2.teamSize = 5;

        System.out.println("Manager 1 Details:");
        m1.displayDetails();

        System.out.println("Manager 2 Details:");
        m2.displayDetails();
    }
}




