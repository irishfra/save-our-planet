/**
 * 
 */
package game;

import java.util.Scanner;

/**
 * 
 */
public abstract class OwnableSquare extends Square {

	// constants
	private static final Player NO_OWNER = null;
	protected static final double LANDING_COST_MULTIPLIER = 0.5;

	// instance variables
	private Player owner;
	private int costToBuy;

	// constructor - no default?
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public OwnableSquare(SquareName name, int costToBuy) {
		super(name);
		this.owner = NO_OWNER; // default - not owned at the start
		this.costToBuy = costToBuy;

	}

	/**
	 * @return the owner
	 */
	public Player getOwner() {
		return owner;
	}

	/**
	 * @param owner the owner to set
	 */
	public void setOwner(Player owner) {
		this.owner = owner;
	}

	/**
	 * @return the isOwned
	 */
	public boolean isOwned() {
		return owner != null;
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
	 * Validates whether the specified Player is the owner of a given square or not.
	 * 
	 * @param player
	 * @return
	 */
	public boolean isOwnedBy(Player player) {
		return this.owner == player;
	}

	/**
	 * Handles the message displayed to tell the Players whether this Square is
	 * owned, and if already owned by someone else, automatically forces the Player
	 * to pay tax or fine them for not being able to pay.
	 */
	public abstract void onLanding(Player player, Board board);

	/**
	 * 
	 * @return
	 */
	public int getLandingCost() {
		return (int) (this.getCostToBuy() * LANDING_COST_MULTIPLIER);
	}

/**
 * Method to be called when a Player wants to sell their square to another Player.
 * Both Players must agree on the sale, and the buyer must have enough credits to complete it.
 * 
 * @param square - The square being sold.
 * @param buyer  - The Player attempting to buy the square.
 */
public void resell(OwnableSquare square, Player buyer) {

    // Get cost of square
    int squareValue = square.getDevelopmentLevelCost();

    // Get current owner
    Player currentOwner = square.getOwner();

    boolean validOption = false;

    // Try-with-resources for automatic closing of Scanner
    try (Scanner scanner = new Scanner(System.in)) {
        do {
            System.out.printf("The cost of this square, %s, is %d Sustainium credits.%n", square.getName(), squareValue);

            // Get buyer's decision
            System.out.printf("%s, would you still like to buy this square?%nEnter \"yes\" or \"no\" then press enter: ", buyer.getName());
            String buyerDecision = scanner.nextLine().trim().toLowerCase();

            // Get seller's decision
            System.out.printf("%s, would you still like to sell this square?%nEnter \"yes\" or \"no\" then press enter: ", currentOwner.getName());
            String sellerDecision = scanner.nextLine().trim().toLowerCase();

            // Process decisions
            if (buyerDecision.equals("yes") && sellerDecision.equals("yes")) {
				
                if (buyer.getCredits().hasEnough(squareValue)) {
                    System.out.println("Sale going ahead...");

                    // Payment
                    buyer.spendSustainiumCredits(squareValue);
                    currentOwner.earnSustainiumCredits(squareValue);

                    // Change ownership
                    square.setOwner(buyer);

                    System.out.printf("Sale complete. %s now owns %s.%n", buyer.getName(), square.getName());

                } else {
                    System.out.printf("Sorry, %s does not have enough credits. Cannot buy.%n", buyer.getName());
                }
                validOption = true;

            } else if (buyerDecision.equals("no") && sellerDecision.equals("yes")) {
                System.out.printf("Sorry, %s has changed their mind and no longer wants to buy.%n", buyer.getName());
                validOption = true;

            } else if (buyerDecision.equals("yes") && sellerDecision.equals("no")) {
                System.out.printf("Sorry, %s has changed their mind and no longer wants to sell.%n", currentOwner.getName());
                validOption = true;

            } else if (buyerDecision.equals("no") && sellerDecision.equals("no")) {
                System.out.println("Looks like you both changed your minds. No sale.");
                validOption = true;

            } else {
                System.out.println("Invalid options. Please choose \"yes\" or \"no\".");
            }

        } while (!validOption);
    }
}



}
