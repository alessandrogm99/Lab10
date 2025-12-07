/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10
 * File: Adjunct.java
 * Description: Adjunct employee class extending Employee.
 */

public class Adjunct extends Employee {

    private double hours;
    private double hrRate;

    /**
     * No-arg constructor.
     * Calls super() and sets hours and hrRate to 0.
     */
    public Adjunct() {
        super();
        this.hours = 0.0;
        this.hrRate = 0.0;
    }

    /**
     * Constructor that sets name, hireYear, idNum, hours, and hourly rate.
     * 
     * @param name     Employee name.
     * @param hireYear Year hired.
     * @param idNum    Employee ID number.
     * @param hours    Hours worked.
     * @param hrRate   Hourly rate.
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Returns hours worked.
     * 
     * @return hours
     */
    public double getHours() {
        return hours;
    }

    /**
     * Sets hours worked.
     * 
     * @param hours The new hours.
     */
    public void setHours(double hours) {
        this.hours = hours;
    }

    /**
     * Returns the hourly rate.
     * 
     * @return hrRate
     */
    public double getHrRate() {
        return hrRate;
    }

    /**
     * Sets the hourly rate.
     * 
     * @param hrRate The new hourly rate.
     */
    public void setHrRate(double hrRate) {
        this.hrRate = hrRate;
    }

    /**
     * Returns the computed salary (hours * hrRate).
     * 
     * @return salary
     */
    public double getSalary() {
        return hours * hrRate;
    }

    /**
     * Returns a String representation of the Adjunct employee.
     * Hours printed with 1 decimal place.
     * Hourly Rate printed with 2 decimal places (no $).
     * Salary printed as currency with commas and 2 decimal places.
     * 
     * @return Adjunct employee information string.
     */
    @Override
    public String toString() {
        String result = super.toString() + "\n";
        String hoursStr = String.format("%.1f", hours);
        String rateStr = String.format("%.2f", hrRate);
        String salaryStr = String.format("$%,.2f", getSalary());
        result += "Hours: " + hoursStr + ", Hourly Rate: " + rateStr + ", Salary: " + salaryStr;
        return result;
    }
}
