package game;

import java.util.Random;

public class Dice {

    /**
     * Rolls two dice and returns the individual rolls and their sum. s
     * 
     * @return A string describing the dice rolls and their sum.
     */
    public static String rollDice() {
        Random random = new Random();
        int max = 6;
        int min = 1;

        // Roll two dice
        int dice1 = random.nextInt(max) + min; // Number between 1 and 6
        int dice2 = random.nextInt(max) + min; // Number between 1 and 6

        // Calculate the sum
        int sum = dice1 + dice2;

        // Return a string describing the rolls and the sum
        return "You rolled a " + dice1 + " and a " + dice2 + " for a total of " + sum + ".";
    }

    // Test the dice roll
    /**
     * 
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(rollDice());
    }
}