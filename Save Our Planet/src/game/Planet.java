/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class Planet extends DevelopableSquare {
	
	// constants
	//private static final int COST_TO_BUY_MULTIPLIER = 1;
	private static final int PLANET_COST = (int)(BASE_COST_TO_BUY * FieldType.PLANET.getCostMultiplier());


	/**
	 * 
	 * @param name
	 */
	public Planet(SquareName name) {
		super(name, PLANET_COST);
	}
	
    @Override
    public FieldType getFieldType() {
        return FieldType.PLANET;
    }

}
