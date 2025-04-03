/**
 * 
 */
package game;


/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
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



}
