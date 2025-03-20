/**
 * 
 */
package game;

import java.util.Map;

/**
 * 
 */
public class Planet extends DevelopableSquare {
	
	// constants
	private static final int COST_TO_BUY_MULTIPLIER = 1;
	private static final int PLANET_COST = BASE_COST_TO_BUY * COST_TO_BUY_MULTIPLIER;


	/**
	 * 
	 * @param name
	 */
	public Planet(SquareName name) {
		super(name, PLANET_COST);
	}

	@Override
	public Map<Integer, String> getDevelopmentNames() {
		// TODO Auto-generated method stub
		return null;
	}
	
    @Override
    public FieldType getFieldType() {
        return FieldType.PLANET;
    }

}
