/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10
 * File: Employee.java
 * Description: Employee class that extends Person.
 */

public class Employee extends Person {

    private int hireYear;
    private String idNum;

    /**
     * No-arg constructor.
     * Calls super() and sets hireYear to 0 and idNum to "Onboarding".
     */
    public Employee() {
        super();
        this.hireYear = 0;
        this.idNum = "Onboarding";
    }

    /**
     * Constructor that sets name, hireYear, and idNum.
     * 
     * @param name     Employee name.
     * @param hireYear Year hired.
     * @param idNum    Employee ID number.
     */
    public Employee(String name, int hireYear, String idNum) {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Returns the employee's hire year.
     * 
     * @return hireYear
     */
    public int getHireYear() {
        return hireYear;
    }

    /**
     * Sets the employee's hire year.
     * 
     * @param hireYear The new hire year.
     */
    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }

    /**
     * Returns the employee's ID number.
     * 
     * @return idNum
     */
    public String getIdNum() {
        return idNum;
    }

    /**
     * Sets the employee's ID number.
     * 
     * @param idNum The new ID.
     */
    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }

    /**
     * Returns the number of years of service.
     * CURRENT_YEAR - hireYear.
     * 
     * @return Years of service.
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Equals method based on idNum.
     * 
     * @param o The object to compare.
     * @return true if the two employees have the same idNum (case-insensitive)
     *         and are of the same class.
     */
    @Override
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass()) {
            Employee copy = (Employee) o;
            if (idNum != null && idNum.equalsIgnoreCase(copy.idNum)) {
                isEqual = true;
            }
        }
        return isEqual;
    }

    /**
     * Returns a String representation of the Employee.
     * Line1: Name: <name>
     * Line2: ID Number: <id>
     * Line3: Year Hired: <hireYear>, Years Of Service: <years>
     * 
     * @return Employee information string.
     */
    @Override
    public String toString() {
        String result = super.toString() + "\n";
        result += "ID Number: " + idNum + "\n";
        result += "Year Hired: " + hireYear + ", Years Of Service: " + getServiceYears();
        return result;
    }
}
