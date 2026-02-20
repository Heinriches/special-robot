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
     * Makes this Square visible. If it was already visible, do nothing.
     */
    public void makeVisible()
    {
        isVisible = true;
        draw();
    }
    
    /**
     * Makes this Square invisible. If it was already invisible, do nothing.
     */
    public void makeInvisible()
    {
        erase();
        isVisible = false;
    }
    
    /**
     * Moves the Square a few pixels to the right.
     */
    public void moveRight()
    {
        moveHorizontal(20);
    }
    
    /**
     * Moves the Square a few pixels to the left.
     */
    public void moveLeft()
    {
        moveHorizontal(-20);
    }
    
    /**
     * Moves the Square a few pixels up.
     */
    public void moveUp()
    {
        moveVertical(-20);
    }
    
    /**
     * Moves the Square a few pixels down.
     */
    public void moveDown()
    {
        moveVertical(20);
    }
}
