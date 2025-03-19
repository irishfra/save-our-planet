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

	/**
	 * 
	 */
	@Override
	public void onLanding(Player player, Board board) {
	    System.out.println(player.getName() + " landed on " + this.getName().getOnLandingMessage());

	    // If square is unowned
	    if (!isOwned()) {
	        System.out.println("This area is unowned and can be bought for " + this.getCostToBuy() + " credits.");
	        // board.promptBuySquare(player, this); // Move buy logic to GameBoard
	        return;
	    }

	     // If square is owned by another player - MUST ALWAYS PAY TAX
		 if (!isOwnedBy(player)) {
	        System.out.println("This square is owned by " + getOwner().getName() + "");
			int tax = this.getDevelopmentCost();
			player.payTax(this, tax);
		//If landing Player is Owner
	    } else {
	        System.out.println("This is your own square (" + player.getName() + ").");
	    }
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


