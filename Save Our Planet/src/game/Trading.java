/**
 * 
 */
package game;

/**
 * Interface to allow players to trade ownership of a space
 * @author josh
 */
public interface Trading {

	/**
	 * Initiate a trade with another player to sell a space	
	 * @param buyer player receiving square
	 * @param developmentLevel current level space has been developed to
	 */
	void trade(Player buyer, Square developmentLevel);
	
}
