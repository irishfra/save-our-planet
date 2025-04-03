/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class Spaceship extends DevelopableSquare {

	// constants
	//private static final double COST_TO_BUY_MULTIPLIER = 0.5;
	private static final int SPACESHIP_COST = (int) (BASE_COST_TO_BUY * FieldType.SPACESHIP.getCostMultiplier());

	/**
	 * 
	 * @param name
	 */
	public Spaceship(SquareName name) {
		super(name, SPACESHIP_COST);
	}

	@Override
	public FieldType getFieldType() {
		return FieldType.SPACESHIP;
	}

}
