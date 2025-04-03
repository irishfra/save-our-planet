/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class BlankSquare extends Square {
	
	public static final TypewriterEffect typewriter = GameEngine.typewriter;
	
	public static final int DEFAULT_TEXT_DELAY_SPEED = GameEngine.DEFAULT_TEXT_DELAY_SPEED;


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
		typewriter.printWithDelay(player.getDisplayName() + " landed on " + this.getName().getFormattedName(), DEFAULT_TEXT_DELAY_SPEED);
		typewriter.printWithDelay(this.getName().getDefaultOnLandingMessage(), DEFAULT_TEXT_DELAY_SPEED);
	}
}
