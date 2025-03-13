/**
 * 
 */
package game;

/**
 * 
 */
public class BlankSquare extends Square {

	/**
	 * @param name
	 */
	public BlankSquare() {
		super(SquareName.BLANK);
	}

	/**
	 * 
	 */
	@Override
	public void onLanding(Player player, GameBoard board) {
	    System.out.println(player.getName() + " landed on " + getName() + ". Nothing happens.");
	}

}
