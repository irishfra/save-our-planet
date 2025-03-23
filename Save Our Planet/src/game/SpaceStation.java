/**
 * 
 */
package game;

/**
 * 
 */
public class SpaceStation extends DevelopableSquare {

	// constants
	//private static final int COST_TO_BUY_MULTIPLIER = 1;
	private static final int SPACE_STATION_COST = (int)(BASE_COST_TO_BUY * FieldType.SPACE_STATION.getCostMultiplier());


	/**
	 * 
	 * @param name
	 */
	public SpaceStation(SquareName name) {
		super(name, SPACE_STATION_COST);
	}
	
    @Override
    public FieldType getFieldType() {
        return FieldType.SPACE_STATION;
    }

}
