import java.awt.*;

/**
 * A square that can be manipulated, and that draws itself on a canvas.
 *
 * @author Michael Kolling and David J. Barnes
 * @version 7.0
 */

public class Square
{
    private int size;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;

    /**
     * Constructor:
     * Creates a new square object at a default position, with a default color.
     */
    public Square()
    {
        size = 60;
        xPosition = 310;
        yPosition = 120;
        color = "red";
        isVisible = false;
    }

    /**
     * Makes this square visible. If it was already visible, do nothing.
     */
    public void makeVisible()
    {
        isVisible = true;
        draw();
    }
    
    /**
     * Makes this square invisible. If it was already invisible, do nothing.
     */
    public void makeInvisible()
    {
        erase();
        isVisible = false;
    }
    
    /**
     * Moves the square a few pixels to the right.
     */
    public void moveRight()
    {
        moveHorizontal(20);
    }
    
    /**
     * Moves the square a few pixels to the left.
     */
    public void moveLeft()
    {
        moveHorizontal(-20);
    }
    
    /**
     * Moves the square a few pixels up.
     */
    public void moveUp()
    {
        moveVertical(-20);
    }
    
    /**
     * Moves the square a few pixels down.
     */
    public void moveDown()
    {
        moveVertical(20);
    }
    
    /**
     * Moves the square horizontally.
     * 
     * @param distance  The number of pixels to move (positive to the right, negative to the left).
     */
    public void moveHorizontal(int distance)
    {
        erase();
        xPosition += distance;
        draw();
    }
    
    /**
     * Moves the square vertically.
     * 
     * @param distance  The number of pixels to move (positive down, negative up).
     */
    public void moveVertical(int distance)
    {
        erase();
        yPosition += distance;
        draw();
    }
    
    /**
     * Slowly moves the square horizontally.
     * 
     * @param distance  The number of pixels to move (positive to the right, negative to the left).
     */
    public void slowMoveHorizontal(int distance)
    {
        int delta;
        
        if(distance < 0)
        {
            delta = -1;
            distance = -distance;
        }
        else{
            delta = 1;
        }
        
        for(int i = 0; i < distance; i++)
        {
            xPosition += delta;
            draw();
        }
    }
    
    /**
     * Slowly moves the square vertically.
     * 
     * @param distance  The number os pixels to move (positive moves down, negative moves up).
     */
    public void slowMoveVertical(int distance)
    {
        int delta;
        
        if(distance < 0)
        {
            delta = -1;
            distance = -distance;
        }
        else
        {
            delta = 1;
        }
        
        for(int i = 0; i < distance; i++)
        {
            yPosition += delta;
            draw();
        }
    }
    
    /**
     * Changes the size of the square.
     * 
     * @param newSize   The new size in pixels (must be >= 0).
     * @throws  IllegalArgumentException    If newSize is negative.
     */
    public void changeSize(int newSize)
    {
        if(newSize < 0)
        {
            throw new IllegalArgumentException("Size cannot be negative: " + newSize);
        }
        erase();
        size = newSize;
        draw();
    }
    
    /**
     * Changes the color of the square.
     * 
     * @param newColor  The new color for the square ("red", "yellow", "blue", "green", "magenta", or "black").
     * @throws IllegalArgumentException     If newColor is not supported.
     */
    public void changeColor(String newColor)
    {
        if(!isValidColor(newColor))
        {
            throw new IllegalArgumentException("Unsupported color: " + newColor);
        }
        color = newColor.toLowerCase();
        draw();
    }
    
    /**
     * Draws the square with current specifications on screen.
     */
    public void draw()
    {
        if(isVisible)
        {
            Canvas canvas = Canvas.getCanvas();
            canvas.draw(this, color, new Rectangle(xPosition, yPosition, size, size));
            canvas.wait(10);
        }
    }
    
    /**
     * Erases the square on the screen.
     */
    public void erase()
    {
        if(isVisible)
        {
            Canvas canvas - Canvas.getCanvas();
            canvas.erase(this);
        }
    }
    
    
    /**
     * Helper method, to validate color strings.
     * 
     * @param color The color string to validate.
     * @return  True if valid, false otherwise.
     */
    private boolean isValidColor(String color)
    {
        return color.equalsIgnoreCase("red") || color.equalsIgnoreCase("yellow") || color.equalsIgnoreCase("blue") 
            || color.equalsIgnoreCase("green") || color.equalsIgnoreCase("magenta") || color.equalsIgnoreCase("black");
    }
}
