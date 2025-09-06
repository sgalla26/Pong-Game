// Imports
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main 
{

	// Creates a new JFrame object that will be used as our screen
    static JFrame f = new JFrame("Pong");
    public static void main(String[] args) 
    {
		// Makes sure the game closes when X is hit
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		// Sets the size of the window for the game to render in
        f.setSize(650,495);
        // Creates a new PongGame class
        PongGame game = new PongGame();
        // Adds game to the JPanel object so it can be rendered
        f.add(game);
        // Sets the JPanel to show up
        f.setVisible(true);

        // Creates a time that will run as the game loop to draw each frame
        Timer timer = new Timer(33, new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                // Calls the function that calualates all the movement and collision 
                game.gameLogic();
                // Redraws the screen after the calculations have been done
                game.repaint();
            }
        });
        // Starts the timer
        timer.start();
	}
            
}