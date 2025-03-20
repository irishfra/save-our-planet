/**
 * 
 */
package game;

import java.util.Map;

/**
 * 
 */
public class SpaceStation extends DevelopableSquare {

	// constants
	private static final int COST_TO_BUY_MULTIPLIER = 1;
	private static final int SPACE_STATION_COST = BASE_COST_TO_BUY * COST_TO_BUY_MULTIPLIER;


	/**
	 * 
	 * @param name
	 */
	public SpaceStation(SquareName name) {
		super(name, SPACE_STATION_COST);
	}

	@Override
	public Map<Integer, String> getDevelopmentNames() {
		// TODO Auto-generated method stub
		return null;
	}
	
    @Override
    public FieldType getFieldType() {
        return FieldType.SPACE_STATION;
    }

}
