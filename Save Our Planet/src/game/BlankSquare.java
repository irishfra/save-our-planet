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
	public void onLanding(Player player, Board board) {
	    System.out.println(player.getDisplayName() + " landed on " + this.getName().getDefaultOnLandingMessage());
	}

}
