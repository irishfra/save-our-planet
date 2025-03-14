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
	protected String field; // Field type (Planet, Space Station, etc.)
    protected String area; // Specific area (p1, p2, sSt1, etc.)
	protected Player owner;
	private boolean isOwned;
	protected int costToBuy;
	
	private static final int PLANET_COST = 60;
    private static final int SPACE_STATION_COST = 60;
    private static final int SPACE_SHIP_COST = 30;
    private static final int VOLCANIC_MOON_COST = 120;
	
	//constructor - no default?
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public OwnableSquare(SquareName name, Player owner, boolean isOwned, String field, String area) {
		super(name);
		this.owner = NO_OWNER; // default - not owned at the start
		this.isOwned = isOwned;
		this.field = field;
		this.area = area;
	}
	
	/**
	 * @return the costToBuy
	 */
	public int getCostToBuy() {
		
		switch (field) {
        case "Planet":
            return PLANET_COST;
        case "Space Station":
            return SPACE_STATION_COST;
        case "Space Ship":
            return SPACE_SHIP_COST;
        case "Volcanic Moon":
            return VOLCANIC_MOON_COST;
        default:
            return 0; // Default case if the field is unrecognized
    }
		
	}

	/**
	 * @param costToBuy the costToBuy to set
	 */
	public void setCostToBuy(int costToBuy) {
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
		return isOwned;
	}

	/**
	 * @param isOwned the isOwned to set
	 */
	public void setOwned(boolean isOwned) {
		this.isOwned = isOwned;
	}

	// still abstract
	public abstract void onLanding(Player player);

}
