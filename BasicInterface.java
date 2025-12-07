/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10 Extra Credit
 * File: BasicInterface.java
 * Description: Basic interface for drawable shapes.
 */

public interface BasicInterface {

    /**
     * Sets the horizontal adjustment (x offset).
     * 
     * @param newXAdj New x adjustment.
     */
    void setXAdj(int newXAdj);

    /**
     * Returns the horizontal adjustment (x offset).
     * 
     * @return xAdj
     */
    int getXAdj();

    /**
     * Sets the vertical adjustment (y offset).
     * 
     * @param newYAdj New y adjustment.
     */
    void setYAdj(int newYAdj);

    /**
     * Returns the vertical adjustment (y offset).
     * 
     * @return yAdj
     */
    int getYAdj();

    /**
     * Draws the shape on the console including the vertical adjustment (yAdj).
     */
    void drawShapeOn();

    /**
     * Draws the shape itself starting at the correct horizontal adjustment (xAdj).
     */
    void drawShape();
}
