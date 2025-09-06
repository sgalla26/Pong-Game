// Imports
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

// Extends JPanel and implements a motion lister for the mouse
public class PongGame extends JPanel implements MouseMotionListener
{
    // Instance Variables
    static final int WINDOW_WIDTH = 640, WINDOW_HEIGHT = 480;
    private Ball gameBall;
    private Paddle userPaddle, pcPaddle;
    private int userScore, pcScore, bounceCount;
    private int userMouseY;
    private int colorCount;
    private int round;

    // Contructor
    public PongGame()
    {
        // Creates a ball object with the given parameters
        gameBall = new Ball(300, 200, 3, 3, 3, Color.GREEN, 10);
        // Creates two paddle objects, one for the player and the other for the computer
        userPaddle = new Paddle(10, 200, 75, 3, Color.BLUE);
        pcPaddle = new Paddle(610, 200, 75, 3, Color.RED);
        // Sets the mouse and score to 0;
        userMouseY = 0;
        userScore = 0; pcScore = 0; bounceCount = 0; colorCount = 0; round = 1;
        // Adds a motion lister to the created object
        addMouseMotionListener(this);
    }

    // Methods      
    // Paints the background and the prints the scores on the screen
    public void paintComponent(Graphics g)
    {
        // Sets the color to black
        g.setColor(Color.BLACK);
        // Fills the background to the given height and width
        g.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
        // Paints the ball and both paddles on the screen
        gameBall.paint(g);
        userPaddle.paint(g);
        pcPaddle.paint(g);
        // Sets the color of the text to white and draws it
        g.setColor(Color.WHITE);
        // Enchancement 5: Change the UI Bar to show the player what round they are on
        g.drawString("Score - User [" + userScore + "]   PC [" + pcScore + "]   Round [" + round + "]", 250, 20);
    }

    // Makes all the calculations for every object in the game
    public void gameLogic()
    {
        // Enchancement 1: Add Sound Effects
        // Sets strings to the path of the music files
        String ballPath = "C:/Users/SamVa/OneDrive/Documents/PC Folders/Pong Game/ballbounce.wav";
        String gameOverPath = "C:/Users/SamVa/OneDrive/Documents/PC Folders/Pong Game/gameover.wav";
        String winPath = "C:/Users/SamVa/OneDrive/Documents/PC Folders/Pong Game/win.wav";
        // Creates Player objects to be used
        Player ball = new Player();
        Player gameOver = new Player();
        Player win = new Player();
        // Calls the method that moves the ball
        gameBall.moveBall();
        // Checks to see if the ball has collided with anything and if so changes the direction
        gameBall.bounceOffEdges(0, WINDOW_HEIGHT);
        // Sets the players paddle to move towards the mouse on the y-axis
        userPaddle.moveTowards(userMouseY);
        // Uses the same y value as the ball
        pcPaddle.moveTowards(gameBall.getY());
        // If returns true, will change the direction of the ball and send it the other direction
        if(userPaddle.checkCollision(gameBall) || pcPaddle.checkCollision(gameBall))
        {
            gameBall.reverseX();
            bounceCount++;
            colorCount++;
            // Play sonud everytime ball bounces
            ball.playMusic(ballPath);
        }
        if(gameBall.getX() < 0)
        {
            pcScore++;
            // Play sound when player looses or wins
            gameOver.playMusic(gameOverPath);
            reset();
        } else if(gameBall.getX() > WINDOW_WIDTH) {
            userScore++;
            win.playMusic(winPath);
            reset();
        }

        // If the ball bounces 5 times, reset variable and increase the ball's speed
        if(bounceCount == 5)
        {
            bounceCount = 0;
            gameBall.increaseSpeed();
            // Enchancement 3: Change the speed of the paddles
            userPaddle.speedUp();
            pcPaddle.speedUp();
            increaseRound();
        }

        // Enchancement 2: Change the color of the ball
        if(colorCount >= 5)
        {
            gameBall.setColor(Color.YELLOW);
        } else if(colorCount >= 10) {
            gameBall.setColor(Color.ORANGE);
        } else if(colorCount >= 15) {
            gameBall.setColor(Color.RED);
        }
    }

    // Method not used
    public void mouseDragged(MouseEvent e)
    {

    }

    // Gets the y value of the mouse 
    public void mouseMoved(MouseEvent e)
    {
        userMouseY = e.getY();
    }

    // Enchancement 4: Have a level system that tells the player what level/difficulty they are on
    public void increaseRound()
    {
        round++;
    }

    // Sets all the variables back to the default and uses a Thread.sleep() to wait a bit before resetting
    public void reset()
    {
        try
        {
            Thread.sleep(1000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        bounceCount = 0;
        colorCount = 0;
        round = 1;
        gameBall.setX(300);
        gameBall.setY(200);
        gameBall.setCx(3);
        gameBall.setCy(3);
        gameBall.setSpeed(3);
        gameBall.setColor(Color.GREEN);
        userPaddle.resetSpeed();
        pcPaddle.resetSpeed();
    }
}