/**
 * 
 */
package game;

/**
 * 
 */
public class TypewriterEffect {
	
	/**
	 * Takes a String input and prints it out character by character at a specified
	 * speed to produce a smooth text interface for the game.
	 * @param text
	 * @param delay
	 */
    public void printWithDelay(String text, int delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delay); // Pause for 'delay' milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(); // Move to the next line after the text is printed
    }

}