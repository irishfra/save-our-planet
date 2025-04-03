/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class SustainiumCredits extends Resource {
	
	// constants
	private static final int STARTING_SUSTAINIUM_CREDITS = 200;
	
	/**
	 * Sets a Player's Sustainium Credits equal to the set starting amount.
	 * @param startingBalance
	 */
    public SustainiumCredits() {
        super(STARTING_SUSTAINIUM_CREDITS);
    }
}
