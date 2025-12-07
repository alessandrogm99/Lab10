/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10 Extra Credit
 * File: ArrowInterface.java
 * Description: Arrow interface for setting arrow dimensions.
 */

public interface ArrowInterface {

    /**
     * Sets the arrow dimensions.
     * 
     * @param newTail  Tail length of the arrow.
     * @param newWidth Width (height) of the arrow head. If even, it will be
     *                 increased by one to become odd.
     */
    void setArrowDim(int newTail, int newWidth);
}
