package game;

import java.util.Comparator;

public class CompareValuesForTurnOrder implements Comparator<Player> {

	@Override
	public int compare(Player o1, Player o2) {
		// TODO Auto-generated method stub
		return Integer.compare(o2.getTurnOrderRoll(), o1.getTurnOrderRoll());
	}

}
