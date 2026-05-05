class Employee {

    // Instance variables (Encapsulation)
    private String employeeId;
    private String name;
    private String department;
    private double salary;

    /* ---------------- Constructors ---------------- */

    // Default Constructor
    Employee() {
        this.employeeId = "EMP000";
        this.name = "Unknown";
        this.department = "Not Assigned";
        this.salary = 0.0;
    }

    // Parameterized Constructor (all fields)
    Employee(String employeeId, String name, String department, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        setSalary(salary); // validation through setter
    }

    // Overloaded Constructor (name & department only)
    Employee(String name, String department) {
        this.employeeId = Company.generateEmployeeId();
        this.name = name;
        this.department = department;
        this.salary = 0.0;
    }

    /* ---------------- Getters and Setters ---------------- */

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    // Salary validation
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative!");
        }
    }

    /* ---------------- Instance Method ---------------- */

    public void displayEmployeeDetails() {
        System.out.println("ID        : " + employeeId);
        System.out.println("Name      : " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary    : " + salary);
        System.out.println("--------------------------------");
    }
}
