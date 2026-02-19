import java.awt.*;
import java.awt.geom.*;

/**
 * A circle that can be manipulated and that draws itself on a canvas.
 *
 * @author Michael Kolling and David J. Barnes
 * @version 7.0
 */

public class Circle
{
    // initialise class-instance attributes
    private int diameter;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;

    /**
     * The constructor-method, used to create a new circle at a default-position with a default-color.
     */
    public Circle()
    {
        // initialise instance variables
        diameter = 68;
        xPosition = 230;
        yPosition = 90;
        color = "blue";
    }

    /**
     * A method to make the circle visible. If it was already visible, do nothing.
     */
    public void makeVisible()
    {
        isVisible = true;
        draw();
    }
    
    /**
     * A method to make the circle invisible. If it was already invisible, do nothing.
     */
    public void makeInvisible()
    {
        erase();
        isVisible = false;
    }
    
    /**
     * A method to move the circle a few pixels to the right.
     */
    public void moveRight()
    {
        moveHorizontal(20);
    }
    
    /**
     * A method to move the circle a few pixels to the left.
     */
    public void moveLeft()
    {
        moveHorizontal(-20);
    }
    
    /**
     * A method to move the circle a few pixels up.
     */
    public void moveUp()
    {
        moveVertical(-20);
    }
    
    /**
     * A method to move the circle a few pixels down.
     */
    public void moveDown()
    {
        moveVertical(20);
    }
    
    /**
     * A method for moving the circle horizontally a number of pixels, by a user-given "distance".
     */
    public void moveHorizontal(int distance)
    {
        erase();
        xPosition += distance;
        draw();
    }
    
    /**
     * A method for moving the circle vertically a number of pixels, by a user-given "distance".
     */
    public void moveVertical(int distance)
    {
        erase();
        yPosition += distance;
        draw();
    }
    
    /**
     * A method for slowly moving the circle horizontally a number of pixels, by a user-given "distance".
     */
    public void slowMoveHorizontal(int distance)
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
            xPosition += delta;
            draw();
        }
    }
    
    /**
     * A method for moving the circle vertically a number of pixels, by a user-given "distance".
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
        
        for(int i= 0; i< distance; i++)
        {
            yPosition += delta;
            draw();
        }
    }
    
    /**
     * A method for changing the size of the circle to a new user-given 'newDiameter", in pixels.
     */
    public void changeSize(int newDiameter)
    {
        erase();
        diameter = newDiameter;
        draw();
    }
    
    /**
     * A method for changing the color of the circle to a new user-given "newColor".
     * (valid colors are: "red", "yellow", "blue", "green", "magenta", and "black")
     */
    public void changeColor(String newColor)
    {
        color = newColor;
        draw();
    }
    
    /**
     * A method for drawing the circle with the current specifications on the screen. 
     */
    public void draw()
    {
        if(isVisible)
        {
            Canvas canvas = Canvas.getCanvas();
            canvas.draw(this, color, new Ellipse2D.Double(xPosition, yPosition,
                                                        diameter, diameter));
            canvas.wait(10);
        }
    }
    
    /**
     * A method for erasing the circle on the screen.
     */
    public void erase()
    {
        if(isVisible)
        {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }
    }
}
