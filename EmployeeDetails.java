class Employee {
    int employeeId;
    String name;
    double salary;

    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}

public class EmployeeDetails {
    public static void main(String[] args) {
        Employee emp1 = new Employee(432, "K Anusri", 30000.00);
        Employee emp2 = new Employee(243, "M Sreeya", 78500.50);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}