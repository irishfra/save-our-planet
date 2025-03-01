/**
 * 
 */
package game;

/**
 * Interface to develop a square
 * @author josh
 */
public interface Developable {

	/**
	 * allow a player to develop a square
	 * @param square square to be developed
	 * @param amount price of new development
	 */
	void developSquare(Square square, int amount);
	
}
