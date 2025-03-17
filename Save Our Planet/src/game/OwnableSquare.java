/**
 * 
 */
package game;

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
	 * @param player
	 * @return
	 */
	public boolean isOwnedBy(Player player) {
		return this.owner == player;
	}

	/**
	 * 
	 */
	@Override
	public void onLanding(Player player, Board board) {
	        if (!isOwned()) {
	            System.out.println(player.getName() + " landed on " + getName().getName() + ". This area is unowned and can be bought for " + costToBuy + " credits.");
	            System.out.println("Would you like to buy this area?");
	            return;
	        }
	        
	        if (this.isOwned() && !this.isOwnedBy(player)) {
	            int tax = getLandingCost();
	            player.payTax(this, tax);
	        } else {
	            System.out.println(player.getName() + " landed on their own square: " + getName() + ".");
	        }
	    }
	
	/**
	 * 
	 * @return
	 */
	public int getLandingCost() {
		return (int) (this.getCostToBuy() * LANDING_COST_MULTIPLIER);
	}
	}
