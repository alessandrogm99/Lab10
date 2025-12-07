/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10
 * File: FullTime.java
 * Description: FullTime employee class extending Employee.
 */

public class FullTime extends Employee {

    private double salary;

    /**
     * No-arg constructor.
     * Calls super() and sets salary to 0.
     */
    public FullTime() {
        super();
        this.salary = 0.0;
    }

    /**
     * Constructor that sets name, hireYear, idNum, and salary.
     * 
     * @param name     Employee name.
     * @param hireYear Year hired.
     * @param idNum    Employee ID number.
     * @param salary   Full-time salary.
     */
    public FullTime(String name, int hireYear, String idNum, double salary) {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * Returns the salary.
     * 
     * @return salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets the salary.
     * 
     * @param salary The new salary.
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Returns a String representation of the FullTime employee.
     * Includes salary formatted as currency with commas and 2 decimal places.
     * 
     * @return FullTime employee information string.
     */
    @Override
    public String toString() {
        String result = super.toString() + "\n";
        String salaryStr = String.format("$%,.2f", salary);
        result += "Salary: " + salaryStr;
        return result;
    }
}
