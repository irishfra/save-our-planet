/**
 * 
 */
package game;

/**
 * Interface to implement the actions a player can take
 * @author josh
 */
public interface Actions {

	//should return an int?
	/**
	 * Rolling two dice
	 * @return a value between 2 and 12(inclusive)
	 */
	int rollDice();
	
	/**
	 * move the player around the board
	 * @param steps - dictated by the value of the dice roll
	 */
	void move(int steps);
	
	/**
	 * allow a player to buy a square
	 * @param square square to be offered for purchase
	 * @param amount price of the square
	 */
	void buySquare(Square square, int amount);
	
	/**
	 * allow a player to invest in another player's square
	 * @param square square to be invested in
	 * @param amount value to be invested
	 */
	void investInDevelopment(Square square, int amount);
	
	/**
	 * Tax to pay to owner of a square
	 * @param owner owner of the square
	 * @param amount price of the rent
	 */
	void payTax(Player owner, int amount);
	
	/**
	 * Action to attempt to steal resources
	 * @param owner owner of the square
	 * @return true if value above 8 is achieved in a dice roll 
	 * @return false if less than 8
	 */
	boolean attemptSteal(Player owner);
	
	
	
	
}
