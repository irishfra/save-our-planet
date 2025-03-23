/**
 * 
 */
package game;

/**
 * 
 */
public class VolcanicMoon extends DevelopableSquare {

	// constants
	//private static final int COST_TO_BUY_MULTIPLIER = 2;
	private static final int VOLCANIC_MOON_COST = (int)(BASE_COST_TO_BUY * FieldType.VOLCANIC_MOON.getCostMultiplier());


	/**
	 * 
	 * @param name
	 */
	public VolcanicMoon(SquareName name) {
		super(name, VOLCANIC_MOON_COST);
	}
	
    @Override
    public FieldType getFieldType() {
        return FieldType.VOLCANIC_MOON;
    }


}
