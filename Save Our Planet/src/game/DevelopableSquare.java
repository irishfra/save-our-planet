/**
 * 
 */
package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 
 */
public abstract class DevelopableSquare extends OwnableSquare {
	
	// constants
	
	/**
	 * All areas start at a base development level of 0.
	 */
	protected static final int BASE_DEVELOPMENT_LEVEL = 1;
	
	/**
	 * The maximum specified development level that all areas can reach is 4.
	 */
	protected static final int MAXIMUM_DEVELOPMENT_LEVEL = 4; 
	
	/**
	 * The base cost to buy for all squares is 60, which is then passed through other
	 * multipliers to dynamically determine the final cost.
	 */
	protected static final int BASE_COST_TO_BUY = 60;
	
	/**
	 * Multiplier which dictates the small percentage of Carbon Points that a Player
	 * stands to lose by paying extra Sustainium Credits to invest in another Player's
	 * area.
	 */
	protected static final double INVESTMENT_CP_DISCOUNT_MULTIPLIER = 0.03; // 3% CP reduction
	
	/**
	 * Multiplier to calculate the number of Sustainium credits that a Player must pay 
	 * to invest in another Player's developed area, as well as how many credits the
	 * Owner of that area then receives.
	 */
	protected static final double INVESTMENT_COST_MULTIPLIER = 0.5;
	
	/**
	 * Multiplier to calculate the number of Carbon Points deducted whenever a Player
	 * develops an area.
	 */
	protected static final double DEVELOPMENT_CARBON_POINT_DEDUCTION_MULTIPLIER = 0.05; // 5% CP reduction
			
	/**
	 * Default name returned when the development name of an area is queried.
	 */
	protected static final String UNDEVELOPED_SQUARE_NAME = "Undeveloped";
	
	/**
	 * Common multipliers for development costs, with array position respective to the
	 * current development level.
	 */
    protected static final double[] DEVELOPMENT_COST_MULTIPLIERS = {1.5, 2.0, 2.5, 4.0};
    
    
    //public SquareName squareName;
    
    /**
     * Global variable: map to store the development names and their respective levels
     * for each of the respective subclasses.
     * Implemented differently for each subclass.
     * @return
     */
    public abstract Map<Integer, String> getDevelopmentNames();
    
    
    
	// instance variables
	private int developmentLevel;
	protected List<String> developmentNames;
	protected FieldType field;
	
	
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public DevelopableSquare(SquareName name, int costToBuy) {
		super(name, costToBuy);
		this.developmentLevel = 1; // default to start with
		this.developmentNames = new ArrayList<>();
	}
	
    public String getDevelopmentName() {
        return developmentLevel == BASE_DEVELOPMENT_LEVEL ? UNDEVELOPED_SQUARE_NAME : getDevelopmentNames().get(developmentLevel);
    }

    public int getDevelopmentCost() {
        if (developmentLevel >= MAXIMUM_DEVELOPMENT_LEVEL) return -1; // No further development
        return (int) (this.getCostToBuy() * DEVELOPMENT_COST_MULTIPLIERS[developmentLevel]);
    }
    
    public void setDevelopmentNames(String... names) {
    	this.developmentNames = List.of(names);
    	}
    
    public String getDevelopmentName(int level) {
        if (level >= 0 && level < developmentNames.size()) {
            return developmentNames.get(level);
        }
        return "Unknown Development";
    }
    
    public void printDevelopmentInfo() {
    	System.out.println("Development Levels for "+ getName() + ":");
    	for (int i = 0; i < developmentNames.size(); i++) {
			System.out.println("Level "+ (i+1)+ ": "+ developmentNames.get(i));
		}
    }

    /**
     * 
     * @param player
     */
    public void develop(Player player, Board board) {
    	if(!board.playerOwnsEntireField(player, this.getFieldType())) {
    		System.out.println("Cannot be developed.");
    		return;
    	} else {
            if (developmentLevel < MAXIMUM_DEVELOPMENT_LEVEL) {
                if (player.getCredits() >= this.getDevelopmentCost()) {
                	String prevName = getDevelopmentName(developmentLevel);
                	
                    player.spendSustainiumCredits(this.getDevelopmentCost());
                    this.developmentLevel++;
                    player.decreaseCarbonPoints(this.getDevelopmentCarbonPointDeduction());
                    String newName = getDevelopmentName(developmentLevel); // Get next level name

                    System.out.println(player.getDisplayName() + " developed " + this.getName().getFormattedName() + " from Level " +
                        (developmentLevel - 1) + " (" + prevName + ") to Level " +
                        developmentLevel + " (" + newName + ").");
                } else {
                    System.out.println("Not enough credits to develop.");
                }
            } else {
                System.out.println("Max development reached.");
            }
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
	
	/**
	 * Calculates the development level cost of an area; in other words, the 'value' of
	 * that area in Sustainium Credits now that it has been developed a respective number
	 * of times.
	 * @param developmentLevel - current development level
	 * @return
	 */
	public int getDevelopmentLevelCost() {
		if(this.developmentLevel == BASE_DEVELOPMENT_LEVEL) {
			return BASE_COST_TO_BUY;
		} else {
			return (int) (this.getCostToBuy() * DEVELOPMENT_COST_MULTIPLIERS[developmentLevel - 1]);
		}
	}
	
	/**
	 * Calculates the cost to invest in another Player's developed area, which in turn
	 * is how many credits this Player receives as a benefit.
	 * @return
	 */
	public int getInvestmentCost() {
		return (int) (this.getDevelopmentLevelCost() * INVESTMENT_COST_MULTIPLIER);
	}
	
	/**
	 * Calculates how many Carbon Points are deducted from a Player's balance whenever
	 * they invest in another Player's owned area.
	 * @return - Carbon Points relative to the current development level at time of
	 * investment * the set multiplier.
	 */
	public int getInvestmentCarbonPointDeduction() {
		return (int) (this.getDevelopmentLevelCost() * INVESTMENT_CP_DISCOUNT_MULTIPLIER);
	}
	
	public int getDevelopmentCarbonPointDeduction() {
		return (int) (this.getDevelopmentLevelCost() * DEVELOPMENT_CARBON_POINT_DEDUCTION_MULTIPLIER);
	}
	
	/**
	 * 
	 */
	@Override
	public int getLandingCost() {
		return (int) (this.getDevelopmentLevelCost() * LANDING_COST_MULTIPLIER);
	}

	/**
	 * 
	 */
	@Override
	public void onLanding(Player player, Board board) {
		System.out.println(player.getDisplayName() + " landed on " + this.getName().getOnLandingMessage());

		// If square is not owned
		if (!isOwned()) {
			System.out.println("This area is unowned and can be bought for " + this.getCostToBuy() + " credits.");
			// board.promptBuySquare(player, this); // Move buy logic to GameBoard
			return;
		}

		// If square is owned by another player, tax is automatically paid
		if (!isOwnedBy(player)) {
			System.out.println("This square is owned by " + getOwner().getDisplayName());

			// if not undeveloped, the development level is printed
			if (this.getDevelopmentLevel() != BASE_DEVELOPMENT_LEVEL) {
				System.out.println("Development level: " + this.getDevelopmentLevel());
			}
			
			// tax is ALWAYS paid first
			player.payTax(this, this.getLandingCost());

		} else { // the Player owns this square themselves
			System.out.println("You own this square, " + player.getDisplayName() + ".");
		}
	}
	
	public abstract FieldType getFieldType(); // Each subclass defines its type

}
