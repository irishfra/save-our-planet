/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public abstract class Square {
	
	// instance variables
	private SquareName name;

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
	
	public abstract void onLanding(Player player, Board board);
	

}
