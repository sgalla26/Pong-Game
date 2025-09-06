// Imports
import java.awt.*;

public class Ball
{
    // Instance Variables
    static final int MAX_SPEED = 7;
    private int x;
    private int y;
    private int cx;
    private int cy;
    private int size;
    private int speed;
    private Color color;

    // Contructor
    public Ball(int x, int y, int cx, int cy, int speed, Color color, int size)
    {
        // Sets the variables to the value given in the object creation
        this.x = x;
        this.y = y;
        this.cx = cx;
        this.cy = cy;
        this.speed = speed;
        this.color = color;
        this.size = size;
    }

    // Methods
    // Sets the color of the ball and fills it in
    public void paint(Graphics g)
    {
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }

    // Adds the speed to the x and y of the ball
    public void moveBall()
    {
        x += cx;
        y += cy;
    }

    // If the y value is greater than the bottom or less than the top, change the y direction of the ball
    public void bounceOffEdges(int top, int bottom)
    {
        if (y > bottom)
        {
            reverseY();
        } else if(y < top) {
            reverseY();
        }
    }


    // Reverses the x by multiplying the speed by -1
    public void reverseX()
    {
        cx *= -1;        
    }

    // Reverses the y by multiplying the speed by -1
    public void reverseY()
    {
        cy *= -1;
    }


    // Returns the y value
    public int getY()
    {
        return y;
    }

    // Returns the x value
    public int getX()
    {
        return x;
    }


    // Returns the size
    public int getSize()
    {
        return size;
    }


    // Sets the x value and returns it
    public int setX(int Nx)
    {
        x = Nx;
        return x;
    }

    // Sets the y value and returns it
    public int setY(int Ny)
    {
        y = Ny;
        return y;
    }

    // Sets the cx value and returns it
    public int setCx(int NCx)
    {
        cx = NCx;
        return cx;
    }

    // Sets the cy value and returns it
    public int setCy(int NCy)
    {
        cy = NCy;
        return cy;
    }

    // Sets the speed value and returns it
    public int setSpeed(int Ns)
    {
        speed = Ns;
        return speed;
    }

    // Increases the speed by one and changes the cx and cy values
    public void increaseSpeed()
    {
        if(speed < MAX_SPEED)
        {
            speed += 2;
            cx = (cx / Math.abs(cx)*speed);
            cy = (cy / Math.abs(cy)*speed);
        }
    }

    public Color setColor(Color color)
    {
        this.color = color;
        return color;
    }
}