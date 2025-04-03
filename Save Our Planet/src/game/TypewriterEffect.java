/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class TypewriterEffect {
	
	/**
	 * Takes a String input and prints it out character by character at a specified
	 * speed to produce a smooth text interface for the game.
	 * 
	 * AI was heavily used to create this method.
	 * @param text
	 * @param delay
	 */
    public void printWithDelay(String text, int delay) {
        // If text contains ANSI escape codes, just print it all at once
        if (text.contains("\u001B") || text.contains("\033[")) {
            System.out.println(text);
            return;
        }
        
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