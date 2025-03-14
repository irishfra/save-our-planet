/**
 * 
 */
package game;

/**
 * 
 */
public abstract class Square {
	
	// instance variables
	protected SquareName name;
	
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
	
	public abstract void onLanding(Player player);
	
	

}
