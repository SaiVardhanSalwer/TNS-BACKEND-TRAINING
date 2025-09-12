package oopsdemo;

public class EncapsulationDemo {
    private int empId;
    private String empName;
    private double salary;

    // getter and setter for empId
    public int getEmpId() {
        return empId;
    }
    public void setEmpId(int empId) {
        this.empId = empId;
    }

    // getter and setter for empName
    public String getEmpName() {
        return empName;
    }
    public void setEmpName(String empName) {
        this.empName = empName;
    }

    // getter and setter for salary
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary! Setting to 0.");
            this.salary = 0;
        }
    }

    // method to display employee details
    public void display() {
        System.out.println("The Employee ID: " + empId);
        System.out.println("The Employee Name: " + empName);
        System.out.println("The Employee Salary: " + salary);
    }
}
