// Imports
import java.awt.*;


public class Paddle
{
    // Instance Variables
    private int height, x, y, speed;
    private Color color;

    static final int PADDLE_WIDTH = 15;

    // Contructor
    public Paddle(int x, int y, int height, int speed, Color color)
    {
        // Sets the values to the values given in the object creation
        this.x = x;
        this.y = y;
        this.height = height;
        this.speed = speed;
        this.color = color;
    }

    // Methods
    // Sets the color and rectangle of the paddle
    public void paint(Graphics g)
    {
        g.setColor(color);
        g.fillRect(x, y, PADDLE_WIDTH, height);
    }

    // Makes the user paddle move towards the mouse
    public void moveTowards(int moveToY)
    {
        // Gets the center of the paddle
        int centerY = y + height / 2;

        if(Math.abs(centerY - moveToY) > speed)
        {
            // If the center is less than the mouse y, move the paddle down
            if(centerY > moveToY)
            {
                y -= speed;
            }

            // Else if the paddle center is higher than mouse y, mvoe the paddle up
            if(centerY < moveToY)
            {
                y += speed;
            }
        }
    }

    // Returns true if ball is colliding with the paddle
    public boolean checkCollision(Ball b)
    {
        // A variable that has the right x value for the computer paddle
        int rightX = x + PADDLE_WIDTH;
        int bottomY = y + height;

        if(b.getX() > (x - b.getSize()) && b.getX() < rightX)
        {
            if(b.getY() > y && b.getY() < bottomY)
            {
                return true;
            }
        }
        
        return false;
    }

    public void speedUp()
    {
        speed += 1;
    }

    public int resetSpeed()
    {
        speed = 3;
        return speed;
    }
}