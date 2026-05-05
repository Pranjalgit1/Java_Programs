public class EmployeeManagementSystem {

    public static void main(String[] args) {

        // Create Company object
        Company company = new Company(5);

        // Create Employees using different constructors
        Employee e1 = new Employee();
        Employee e2 = new Employee("EMP100", "ABHISHEK", "ECE", 50000);
        Employee e3 = new Employee("Ramesh", "CSE");
        

        // Set salary using setter
        e3.setSalary(60000);

        // Add employees to company
        company.addEmployee(e1);
        company.addEmployee(e2);
        company.addEmployee(e3);

        // Update salary
        company.updateEmployeeSalary(e3.getEmployeeId(), 65000);

        // Find employee
        Employee found = company.findEmployeeById(e2.getEmployeeId());
        if (found != null) {
            System.out.println("\nEmployee Found:");
            found.displayEmployeeDetails();
        }

        // List all employees
        company.listAllEmployees();

        // Display total salary expense
        System.out.println("Total Company Salary Expense: " +
                Company.getCompanyTotalSalaryExpense());
    }
}
