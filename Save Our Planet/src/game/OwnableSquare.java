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
	public OwnableSquare(SquareName name, Player owner, boolean isOwned, int costToBuy) {
		super(name);
		this.owner = NO_OWNER; // default - not owned at the start
		this.isOwned = isOwned;
		this.costToBuy = costToBuy;

	}

	/**
	 * 
	 */
	public boolean isOwned() {
		return owner != null;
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
		return isOwned;
	}

	/**
	 * @param isOwned the isOwned to set
	 */
	public void setOwned(boolean isOwned) {
		this.isOwned = isOwned;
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
	 * 
	 */
	@Override
	public void onLanding(Player player, Board board) {
	        if (!isOwned()) {
	            System.out.println(player.getName() + " landed on " + getName() + ". This area is unowned and can be bought for " + costToBuy + " credits.");
	            return;
	        }

	        if (owner != player) {
	            double toll = this.costToBuy * LANDING_COST_MULTIPLIER;
	            int correctedToll = (int) toll;
	            player.spendSustainiumCredits(correctedToll);
	            owner.earnSustainiumCredits(correctedToll);
	            System.out.println(player.getName() + " landed on " + getName() + " owned by " + owner.getName() + " and paid " + correctedToll + " credits in fees.");
	        } else {
	            System.out.println(player.getName() + " landed on their own square: " + getName() + ".");
	        }
	    }
	}
