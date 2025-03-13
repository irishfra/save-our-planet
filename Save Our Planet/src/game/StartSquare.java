/**
 * 
 */
package game;

/**
 * 
 */
public class StartSquare extends Square {
	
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
	 * @return
	 */
	public int getPassReward() {
		return PASSING_START_REWARD;
	}

	@Override
	public void onLanding(Player player, GameBoard board) {
		player.earnSustainiumCredits(PASSING_START_REWARD);
	    System.out.println(player.getName() + " landed on " + getName() + " and received " + PASSING_START_REWARD + " credits.");
	    }
}
