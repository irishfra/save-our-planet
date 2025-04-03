/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class CarbonPoints extends Resource {
	
	// constants
	private static final int STARTING_CARBON_POINTS = 800;
	
	/**
	 * Sets a Player's Carbon Points equal to the set starting amount.
	 * @param startingBalance
	 */
    public CarbonPoints() {
        super(STARTING_CARBON_POINTS);
    }

}
