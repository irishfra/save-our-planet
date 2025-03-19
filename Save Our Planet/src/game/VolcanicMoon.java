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

		// If square is owned by another player, tax is automatically paid
		if (!isOwnedBy(player)) {
			System.out.println("This square is owned by " + getOwner().getDisplayName());

			// if not undeveloped, the development level is printed
			if (this.getDevelopmentLevel() != BASE_DEVELOPMENT_LEVEL) {
				System.out.println("Development level: " + this.getDevelopmentLevel());
			}
			
			// tax is ALWAYS paid first
			int tax = getDevelopmentLevelCost();
			player.payTax(this, tax);
			System.out.println("You paid " + tax + " Sustainium Credits in tax.");

		} else { // the Player owns this square themselves
			System.out.println("You own this square, " + player.getDisplayName() + ".");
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
