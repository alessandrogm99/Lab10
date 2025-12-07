/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10
 * File: Person.java
 * Description: Person class for Lab 10.
 */

public class Person {

    private String name;
    public static final int CURRENT_YEAR = 2025; // set to 2025

    /**
     * No-arg constructor. Sets name to "No name yet".
     */
    public Person() {
        this.name = "No name yet";
    }

    /**
     * Constructor that sets the name.
     * 
     * @param name The person's name.
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * Sets the person's name.
     * 
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the person's name.
     * 
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns a String representation of the person.
     * 
     * @return "Name: <name>"
     */
    @Override
    public String toString() {
        return "Name: " + name;
    }
}
