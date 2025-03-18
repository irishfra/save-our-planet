package game;

import java.util.Comparator;

public class CompareForDeterminingWinner implements Comparator<Player> {

	@Override
    public int compare(Player o1, Player o2) {
        int carbonComparison = Integer.compare(o1.getCarbonPoints(), o2.getCarbonPoints());
        
        // If carbon points are tied, compare by credits (higher credits win)
        if (carbonComparison == 0) {
            return Integer.compare(o2.getCredits(), o1.getCredits()); // Descending order for credits
        }

        return carbonComparison;
    }
}
