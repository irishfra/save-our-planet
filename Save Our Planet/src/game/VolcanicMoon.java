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

	/**
	 * 
	 */
	@Override
	public void onLanding(Player player, Board board) {
	    System.out.println(player.getDisplayName() + " landed on " + this.getName().getOnLandingMessage());

	    // If square is unowned
	    if (!isOwned()) {
	        System.out.println("This area is unowned and can be bought for " + this.getCostToBuy() + " credits.");
	        // board.promptBuySquare(player, this); // Move buy logic to GameBoard
	        return;
	    }

	    // If square is owned by another player
	    if (!isOwnedBy(player)) {
	        System.out.println("This square is owned by " + getOwner().getDisplayName());
	        
	        if (this.getDevelopmentLevel() == BASE_DEVELOPMENT_LEVEL) {
	            int tax = getLandingCost();
	            player.payTax(this, tax);
	        } else {
	            System.out.println("Development level: " + this.getDevelopmentLevel());
	            // board.promptLandingDecision(player, this); // Move user choices elsewhere
	        }
	    } else {
	        System.out.println(player.getDisplayName() + " owns this square.");
	    }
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
