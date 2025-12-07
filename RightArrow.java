/**
 * Name: Alessandro Greco Munoz
 * Date: 12/6/2025
 * Course: CISC 190 - Lab 10 Extra Credit
 * File: RightArrow.java
 * Description: Right-pointing arrow shape.
 */

public class RightArrow extends BasicShape implements ArrowInterface {

    private int tail;
    private int width;

    /**
     * Default constructor: xAdj=0, yAdj=0, tail=5, width=5.
     */
    public RightArrow() {
        this(0, 0, 5, 5);
    }

    /**
     * Constructor that sets xAdj, yAdj, tail, and width.
     * 
     * @param xAdj  Horizontal adjustment.
     * @param yAdj  Vertical adjustment.
     * @param tail  Tail length.
     * @param width Arrow head width (height).
     */
    public RightArrow(int xAdj, int yAdj, int tail, int width) {
        super(xAdj, yAdj);
        setArrowDim(tail, width);
    }

    @Override
    public void setArrowDim(int newTail, int newWidth) {
        this.tail = newTail;
        // ensure width is odd
        if (newWidth % 2 == 0) {
            newWidth++;
        }
        this.width = newWidth;
    }

    /**
     * Draws the right arrow using xAdj, tail, and width.
     */
    @Override
    public void drawShape() {
        int mid = width / 2;

        for (int row = 0; row < width; row++) {

            // xAdj spaces
            drawSpaces(getXAdj());

            // draw the tail as a solid block
            drawStars(tail);

            // one space between tail and head
            System.out.print(" ");

            // head thickness changes per row to create a triangle
            int offset = Math.abs(row - mid);
            int headStars = width - offset;

            drawStars(headStars);

            System.out.println();
        }
    }

    /**
     * Helper method to draw spaces.
     */
    private void drawSpaces(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }

    /**
     * Helper method to draw stars.
     */
    private void drawStars(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print("*");
        }
    }
}
