/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10 Extra Credit
 * File: ArrowDemo.java
 * Description: Driver class that demonstrates RightArrow and LeftArrow.
 */

public class ArrowDemo {

    public static void main(String[] args) {

        // a) Create a default RightArrow object, right1
        RightArrow right1 = new RightArrow();

        // b) Draw right1 object
        right1.drawShapeOn();
        System.out.println();

        // c) Adjust object in (a) to xAdj of 10
        right1.setXAdj(10);

        // d) Draw right1 object
        right1.drawShapeOn();
        System.out.println();

        // e) Adjust object in (a) to yAdj of 5
        right1.setYAdj(5);

        // f) Draw right1 object
        right1.drawShapeOn();
        System.out.println();

        // g) Simultaneously adjust object in (a) tail to 10 and width to 15
        right1.setArrowDim(10, 15);

        // h) Draw right1 object
        right1.drawShapeOn();
        System.out.println();

        // i) Create a 2nd RightArrow object (right2) with xAdj =5, yAdj =10, tail=15 and width=14
        RightArrow right2 = new RightArrow(5, 10, 15, 14);

        // j) Draw right2 object
        right2.drawShapeOn();
        System.out.println();

        // k) Create a LeftArrow object (left1) with xAdj =13, yAdj =0, tail=15 and width=15
        LeftArrow left1 = new LeftArrow(13, 0, 15, 15);

        // l) Draw left1 object
        left1.drawShapeOn();
        System.out.println();

        // m) Simultaneously adjust object in (k) tail to 10 and width to 10
        left1.setArrowDim(10, 10);

        // n) Draw left1 object
        left1.drawShapeOn();
        System.out.println();

        // o) Adjust object in (k) to xAdj of 5
        left1.setXAdj(5);

        // p) Draw left1 object
        left1.drawShapeOn();
        System.out.println();

        // q) Adjust object in (k) to yAdj of 5
        left1.setYAdj(5);

        // r) Draw left1 object
        left1.drawShapeOn();
        System.out.println();

        // s) Create a default LeftArrow object, left2
        LeftArrow left2 = new LeftArrow();

        // t) Draw left2 object
        left2.drawShapeOn();
        System.out.println();
    }
}
