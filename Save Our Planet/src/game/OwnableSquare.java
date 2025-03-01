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
	
	// instance variables
	private Player owner;
	private boolean isOwned;

	
	//constructor - no default?
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public OwnableSquare(SquareName name, Player owner, boolean isOwned) {
		super(name);
		this.owner = NO_OWNER; // default - not owned at the start
		this.isOwned = isOwned;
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

	// still abstract
	public abstract void onLanding();

}
