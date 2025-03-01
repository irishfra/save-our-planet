/**
 * 
 */
package game;

/**
 * 
 */
public abstract class DevelopableSquare extends OwnableSquare {
	
	// constants
	private static final int BASE_DEVELOPMENT_LEVEL = 0;
	private static final int MAXIMUM_DEVELOPMENT_LEVEL = 4; // saves another variable
	
	// instance variables
	private int costToBuy;
	private int developmentLevel;
	
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public DevelopableSquare(SquareName name, Player owner, boolean isOwned,
			int costToBuy, int developmentLevel) {
		super(name, owner, isOwned);
		this.costToBuy = costToBuy;
		this.developmentLevel = BASE_DEVELOPMENT_LEVEL; // default to start with
	}
	/**
	 * @return the costToBuy
	 */
	public int getCostToBuy() {
		return costToBuy;
	}

	/**
	 * @param costToBuy the costToBuy to set
	 */
	public void setCostToBuy(int costToBuy) {
		this.costToBuy = costToBuy;
	}

	/**
	 * @return the developmentLevel
	 */
	public int getDevelopmentLevel() {
		return developmentLevel;
	}

	/**
	 * @param developmentLevel the developmentLevel to set
	 */
	public void setDevelopmentLevel(int developmentLevel) {
		this.developmentLevel = developmentLevel;
	}
	

	// still abstract
	public abstract void onLanding();

}
