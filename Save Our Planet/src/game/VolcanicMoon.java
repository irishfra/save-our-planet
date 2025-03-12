/**
 * 
 */
package game;

import java.util.Map;

/**
 * 
 */
public class VolcanicMoon extends DevelopableSquare {
	
	// constants
	private static final int COST_TO_BUY_MULTIPLIER = 2;
	private static final int VOLCANIC_MOON_COST = BASE_COST_TO_BUY * COST_TO_BUY_MULTIPLIER;

	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 * @param costToBuy
	 * @param developmentLevel
	 */
	public VolcanicMoon(SquareName name, Player owner, boolean isOwned, int costToBuy, int developmentLevel) {
		super(name, owner, isOwned, VOLCANIC_MOON_COST, developmentLevel);
	}

	@Override
	public void onLanding() {
		// TODO Auto-generated method stub

	}

	@Override
	public void develop() {
		if(this.getDevelopmentLevel() < DevelopableSquare.MAXIMUM_DEVELOPMENT_LEVEL) {
			
		}

	}

	@Override
	public Map<Integer, String> getDevelopmentNames() {
		// TODO Auto-generated method stub
		return null;
	}

}
