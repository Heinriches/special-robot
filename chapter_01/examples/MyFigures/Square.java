import java.awt.*;

/**
 * A square that can be manipulated, and that draws itself on a canvas.
 *
 * @author Michael Kolling and David J. Barnes
 * @version 7.0
 */

public class Square
{
    // instance variables
    private int size;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;

    /**
     * Constructor for objects of class Square.
     * (Creates a new square object at a default position, with a default color)
     */
    public Square()
    {
        // initialise instance variables
        size = 60;
        xPosition = 310;
        yPosition = 120;
        color = "red";
        isVisible = false;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }
}
