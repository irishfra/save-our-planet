/**
 * 
 */
package game;

/**
 * 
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
