/**
 * 
 */
package game;

import java.util.Map;

/**
 * 
 */
public abstract class DevelopableSquare extends OwnableSquare {
	
	// constants
	protected static final int BASE_DEVELOPMENT_LEVEL = 0;
	protected static final int MAXIMUM_DEVELOPMENT_LEVEL = 4; // saves another variable
	protected static final int BASE_COST_TO_BUY = 60;
	protected static final double INVESTMENT_DISCOUNT_MULTIPLIER = 0.03; // 3% CP reduction
	protected static final String UNDEVELOPED_SQUARE_NAME = "Undeveloped";
	
	// common multipliers for development costs
    protected static final double[] DEVELOPMENT_COST_MULTIPLIERS = {1.5, 2.0, 2.5, 4.0};
    
    // implemented differently for each subclass
    public abstract Map<Integer, String> getDevelopmentNames();
	
    
	// instance variables
	private int developmentLevel;
	
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public DevelopableSquare(SquareName name, Player owner, boolean isOwned,
			int costToBuy, int developmentLevel) {
		super(name, owner, isOwned, costToBuy);
		this.developmentLevel = BASE_DEVELOPMENT_LEVEL; // default to start with
	}
	
    public String getDevelopmentName() {
        return developmentLevel == BASE_DEVELOPMENT_LEVEL ? UNDEVELOPED_SQUARE_NAME : getDevelopmentNames().get(developmentLevel);
    }

    public int getDevelopmentCost() {
        if (developmentLevel >= MAXIMUM_DEVELOPMENT_LEVEL) return -1; // No further development
        return (int) (this.getCostToBuy() * DEVELOPMENT_COST_MULTIPLIERS[developmentLevel]);
    }

    /**
     * 
     * @param player
     */
    public void develop(Player player) {
        if (developmentLevel < MAXIMUM_DEVELOPMENT_LEVEL) {
            if (player.getSustainiumCredits().getBalance() >= this.getDevelopmentCost()) {
                player.getSustainiumCredits().deduct((this.getDevelopmentCost());
                this.developmentLevel++;
                System.out.println(player.getName() + " developed " + name + " to " + getDevelopmentName());
            } else {
                System.out.println("Not enough credits to develop!");
            }
        } else {
            System.out.println("Max development reached!");
        }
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
	/**
	 * 
	 */
	public abstract void onLanding();
	

}
