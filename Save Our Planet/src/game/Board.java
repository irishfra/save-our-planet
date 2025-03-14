/**
 * 
 */
package game;

import java.util.HashMap;
import java.util.Map;

/**
 * 
 */
public class Board {

	public static final int TOTAL_SQUARES = 12;
	
    private static Map<Integer, Square> squares = new HashMap<Integer, Square>(); // more flexible

    
    /**
     * Creating and setting up the board for each game.
     */
//    // CHANGES NEEDED
//    public static void setUpBoard() {
//
//        squares[1] = new PlanetField("Wind Planet", 60, 30, new String[]{"Wind Turbine 1", "Wind Turbine 2", "Wind Turbine 3"});
//        squares[2] = new PlanetField("Mining Planet", 60, 30, new String[]{"Lithium 1", "Lithium 2", "Lithium 3"});
//        squares[3] = new PlanetField("Hydro Planet", 60, 30, new String[]{"Water Mill 1", "Water Mill 2", "Water Mill 3"});
//        squares[4] = new PlanetField("Space Station", 60, 30, new String[]{"Research & Innovation", "Solar Harvesting", "Eco-habitat Station"});
//        squares[5] = new PlanetField("Spaceship", 30, 15, new String[]{"Bio-organic Greenhouse", "Fusion Core Restoration"});
//        squares[6] = new Square("Cosmic Void", player -> System.out.println(player.getName() + " entered the Cosmic Void. Nothing happens."));
//        squares[7] = new PlanetField("Volcanic Moon", 120, 60, new String[]{"Inferma Prime", "Magma Moon"});
//        squares[8] = new PlanetField("Solar Harvesting", 60, 30, new String[]{"Solar panels", "Energy storage banks", "Solar flare management system"});
//        squares[9] = new PlanetField("Eco-habitat Station", 60, 30, new String[]{"Hydroponic forms", "Atmospheric recycling unit", "Zero-waste processing lab"});
//        squares[10] = new PlanetField("Bio-organic Greenhouse", 30, 15, new String[]{"Seed nursery", "Cross-species genetics", "Bio harvest hub"});
//        squares[11] = new PlanetField("Magma Moon", 120, 60, new String[]{"Steam vent tap", "Deep core tap", "Lava flow generator"});
//    }

    
    // Retrieves the square at the given position
    public static Square getSquare(int position) {
        if (position >= 0 && position < TOTAL_SQUARES) {
            return squares.get(position - 1); 
        }
        throw new IllegalArgumentException("Invalid square position: " + position);
    }
    
    /**
     * Handles the movement of a Player to a new Square when they take their turn.
     * @param player
     * @param rollResult
     */
    public void movePlayer(Player player, int rollResult) {
        int currentPosition = player.getPosition();
        int newPosition = (currentPosition + rollResult) % squares.size();

        player.setPosition(newPosition);
        Square landedSquare = getSquare(newPosition);
        System.out.println(player.getName() + " moves to " + landedSquare.getName());

        landedSquare.onLanding(player, this); // passes this method to the relevant square
    }
	
}
