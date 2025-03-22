/**
 * 
 */
package game;

/**
 * 
 */
public class StartSquare extends Square {
	
	public static final TypewriterEffect typewriter = GameEngine.typewriter;
	
	public static final int DEFAULT_TEXT_DELAY_SPEED = GameEngine.DEFAULT_TEXT_DELAY_SPEED;

	public static final int PASSING_START_REWARD = 200; // in Sustainium Credits

	/**
	 * @param name
	 */
	public StartSquare() {
		super(SquareName.START);
	}

	/**
	 * Allows a Player to be awarded a set number of Sustainium Credits as a reward
	 * for passing the START square.
	 * 
	 * @return
	 */
	public int getPassReward() {
		return PASSING_START_REWARD;
	}

	@Override
	public void onLanding(Player player, Board board) {
		typewriter.printWithDelay(player.getDisplayName() + " landed on " + this.getName().getFormattedName(), DEFAULT_TEXT_DELAY_SPEED);
		typewriter.printWithDelay(this.getName().getDefaultOnLandingMessage(), DEFAULT_TEXT_DELAY_SPEED);
	}

}
