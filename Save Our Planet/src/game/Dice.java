package game;

import java.util.Random;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class Dice {


    private Random random;
 
    public Dice() {
        this.random = new Random();
    }
 
    public int[] rollDice() {
        int die1 = random.nextInt(3) + 1;
        int die2 = random.nextInt(3) + 1;
        return new int[]{die1, die2}; // Return both dice as an array
    }
    
}


