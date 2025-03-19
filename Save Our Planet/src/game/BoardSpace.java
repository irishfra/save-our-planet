/**
 * 
 */
package game;

/**
 * 
 */
public interface BoardSpace {
	
	
	void landOn(Player player); //define actions when a player lands on this square
	String getName(); // Method to retrieve the name of the square

		int getCostToBuy(); //cost to buy the square, if applicable (returns 0 if not for sale)
		int getCostToLand(Player player); //retrieve the cost for a player to land on this square
		
		boolean isDeveloped();//method to check if the square is developed 
	}
