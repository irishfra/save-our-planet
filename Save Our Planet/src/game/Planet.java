/**
 * 
 */
package game;

/**
 * 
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
