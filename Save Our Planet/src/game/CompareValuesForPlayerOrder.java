/**
 * 
 */
package game;

import java.util.Comparator;

/**
 * 
 */
public class CompareValuesForPlayerOrder implements Comparator<Player> {

	@Override
	public int compare(Player o1, Player o2) {
		// TODO Auto-generated method stub
		return Integer.compare(o1.getPosition(), o2.getPosition());
	}

}
