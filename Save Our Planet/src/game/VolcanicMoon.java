/**
 * 
 */
package game;

import java.util.Map;
import java.util.Scanner;

/**
 * 
 */
public class VolcanicMoon extends DevelopableSquare {

	// constants
	private static final int COST_TO_BUY_MULTIPLIER = 2;
	private static final int VOLCANIC_MOON_COST = BASE_COST_TO_BUY * COST_TO_BUY_MULTIPLIER;


	/**
	 * 
	 * @param name
	 */
	public VolcanicMoon(SquareName name) {
		super(name, VOLCANIC_MOON_COST);
	}

	@Override
	public Map<Integer, String> getDevelopmentNames() {
		// TODO Auto-generated method stub
		return null;
	}
	
    @Override
    public FieldType getFieldType() {
        return FieldType.VOLCANIC_MOON;
    }


}
