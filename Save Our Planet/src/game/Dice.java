/**
 * 
 */
package game;

import java.util.Random;

/**
 * 
 */
public class Dice {

    private Random random;
 
    public Dice() {
        this.random = new Random();
    }
 
    public int[] rollDice() {
        int die1 = random.nextInt(6) + 1;
        int die2 = random.nextInt(6) + 1;
        return new int[]{die1, die2}; // Return both dice as an array
    }

}
