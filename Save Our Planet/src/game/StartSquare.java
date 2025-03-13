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
	public StartSquare(SquareName name) {
		super(name);
		// TODO Auto-generated constructor stub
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
	public void onLanding() {
		// TODO Auto-generated method stub
	}

}
