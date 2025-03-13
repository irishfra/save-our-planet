/**
 * 
 */
package game;

/**
 * 
 */
public abstract class Square {
	
	// instance variables
	private SquareName name;
	
	// constructor - no default allowed?
	// also need to validate if the owner can be set to null initially
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public Square(SquareName name) {
		this.name = name;
	}
	
	// methods
	
	/**
	 * @return the name
	 */
	public SquareName getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(SquareName name) {
		this.name = name;
	}
	
	/**
	 * Checks whether a Square is ownable and returns true or false.
	 * @return
	 */
    public boolean isOwnable() {
        return this instanceof OwnableSquare;
    }

    /**
     * Checks whether a Square is developable and returns true or false.
     * @return
     */
    public boolean isDevelopable() {
        return this instanceof DevelopableSquare;
    }
	
	public abstract void onLanding(Player player, GameBoard board);
	

}
