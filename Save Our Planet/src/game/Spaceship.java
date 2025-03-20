/**
 * 
 */
package game;

import java.util.Map;

/**
 * 
 */
public class Spaceship extends DevelopableSquare {

	// constants
	private static final double COST_TO_BUY_MULTIPLIER = 0.5;
	private static final int SPACESHIP_COST = (int) (BASE_COST_TO_BUY * COST_TO_BUY_MULTIPLIER);

	/**
	 * 
	 * @param name
	 */
	public Spaceship(SquareName name) {
		super(name, SPACESHIP_COST);
	}

	@Override
	public Map<Integer, String> getDevelopmentNames() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FieldType getFieldType() {
		return FieldType.SPACESHIP;
	}

}
