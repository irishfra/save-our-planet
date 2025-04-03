/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 * 
 * Interface to implement the actions a player can take
 * @author josh
 */
public interface Actions {

	/**
	 * Rolling two dice
	 * @return a value between 2 and 12(inclusive)
	 */
	void takeTurn(Board board, Dice dice);
	
	/**
	 * allow a player to buy a square
	 * @param square square to be offered for purchase
	 */
	void buyArea(OwnableSquare square, Board board);
	
	/**
	 * allow a player to invest in another player's square
	 * @param square square to be invested in
	 * @param amount value to be invested
	 */
	boolean investInDevelopment(DevelopableSquare square);
	
	/**
	 * Tax to pay to owner of a square
	 * @param owner owner of the square
	 * @param amount price of the rent
	 */
	void payTax(OwnableSquare square, int amount);
	
	/**
	 * Action to attempt to steal resources
	 * @param owner owner of the square
	 * @return true if value above 8 is achieved in a dice roll 
	 * @return false if less than 8
	 */
	void attemptSteal(Player target, OwnableSquare square, Dice dice);
	
	
}
