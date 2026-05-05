class Company {

    // Static variable for unique Employee ID generation
    private static int nextEmployeeId = 1;

    // Static variable to track total salary expense
    private static double totalSalaryExpense = 0.0;

    // Array of Employee objects (fixed size)
    private Employee[] employees;
    private int count = 0;

    // Constructor
    Company(int size) {
        employees = new Employee[size];
    }

    /* ---------------- Static Method ---------------- */

    public static String generateEmployeeId() {
        return String.format("EMP%03d", nextEmployeeId++);
    }

    /* ---------------- Instance Methods ---------------- */

    // Add employee
    public void addEmployee(Employee emp) {
        if (count < employees.length) {
            employees[count++] = emp;
            totalSalaryExpense += emp.getSalary();
        } else {
            System.out.println("Employee array is full! (Conceptually, it can be expanded)");
        }
    }

    // Find employee by ID
    public Employee findEmployeeById(String id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmployeeId().equals(id)) {
                return employees[i];
            }
        }
        return null;
    }

    // Update employee salary
    public void updateEmployeeSalary(String id, double newSalary) {
        Employee emp = findEmployeeById(id);
        if (emp != null) {
            totalSalaryExpense -= emp.getSalary(); // remove old salary
            emp.setSalary(newSalary);
            totalSalaryExpense += emp.getSalary(); // add new salary
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // List all employees
    public void listAllEmployees() {
        System.out.println("\n--- Employee List ---");
        for (int i = 0; i < count; i++) {
            employees[i].displayEmployeeDetails();
        }
    }

    /* ---------------- Static Method ---------------- */

    public static double getCompanyTotalSalaryExpense() {
        return totalSalaryExpense;
    }
}
