/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10 Extra Credit
 * File: BasicShape.java
 * Description: Abstract base class for shapes implementing BasicInterface.
 */

public abstract class BasicShape implements BasicInterface {

    private int xAdj;
    private int yAdj;

    /**
     * Default constructor sets xAdj and yAdj to 0.
     */
    public BasicShape() {
        this(0, 0);
    }

    /**
     * Constructor that sets xAdj and yAdj.
     * 
     * @param xAdj Horizontal adjustment.
     * @param yAdj Vertical adjustment.
     */
    public BasicShape(int xAdj, int yAdj) {
        this.xAdj = xAdj;
        this.yAdj = yAdj;
    }

    @Override
    public void setXAdj(int newXAdj) {
        this.xAdj = newXAdj;
    }

    @Override
    public int getXAdj() {
        return xAdj;
    }

    @Override
    public void setYAdj(int newYAdj) {
        this.yAdj = newYAdj;
    }

    @Override
    public int getYAdj() {
        return yAdj;
    }

    /**
     * Draws the shape on the console including vertical adjustment (yAdj).
     * First prints yAdj blank lines, then calls drawShape().
     */
    @Override
    public void drawShapeOn() {
        for (int i = 0; i < yAdj; i++) {
            System.out.println();
        }
        drawShape();
    }

    /**
     * Draws the shape itself (must be implemented by subclasses).
     */
    @Override
    public abstract void drawShape();
}
