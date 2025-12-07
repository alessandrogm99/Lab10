/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10
 * File: HRDemo.java
 * Description: Driver class that tests Person, Employee, FullTime, and Adjunct.
 */

public class HRDemo {

    public static void main(String[] args) {

        // 1) FullTime fred
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);

        // 2) Adjunct barney
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);

        // 3) Default FullTime wilma
        FullTime wilma = new FullTime();

        // 4–7) Update wilma
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        // 8) Employee betty
        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");

        // 9) FullTime wilma2
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);

        // 10) staff array of most general superclass: Person
        Person[] staff = { fred, barney, wilma, betty, wilma2 };

        // 11) Print each element of staff
        for (int i = 0; i < staff.length; i++) {
            System.out.println("Employee" + (i + 1));
            System.out.println(staff[i]);
            System.out.println();
        }

        // 12) Use equals to determine if wilma and wilma2 are the same person
        boolean same = wilma.equals(wilma2);
        System.out.println("wilma and wilma2 are the same person: " + same);
        System.out.println();

        // 13) After confirming, update wilma's name
        if (same) {
            wilma.setName("Slate, Wilma");
        }

        // 14) staff2 array
        Person[] staff2 = { fred, barney, wilma, betty };

        // 15) Repeat printing for staff2
        for (int i = 0; i < staff2.length; i++) {
            System.out.println("Employee" + (i + 1));
            System.out.println(staff2[i]);
            System.out.println();
        }
    }
}
