public class Employee {
    private int employeeId;
    private String position;
    private double baseSalary;

    public Employee() {}

    public Employee(int employeeId, String position, double baseSalary) {
        this.employeeId = employeeId;
        this.position = position;
        this.baseSalary = baseSalary;
    }

    public void setEmployeeId(int id) {
        this.employeeId = id;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getPosition() {
        return position;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}
