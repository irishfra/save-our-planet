/**
 * 
 */
package game;

/**
 * 
 */
public class Board {

	public static final int TOTAL_SQUARES = 12;
    private static BoardSpace[] squares = new BoardSpace[TOTAL_SQUARES];

    
    /**
     * initalise the board for the game
     */
    public static void initializeBoard() {
    	
        squares[0] = (BoardSpace) new Square("Galactic Conservation HQ") {
            @Override
            public void landOn(Player player) {
                player.collectCredits(200);
                System.out.println(player.getName() + " collected 200 credits from Galactic Conservation HQ.");
            }
        };

        squares[1] = new PlanetField("Wind Planet", 60, 30, new String[]{"Wind Turbine 1", "Wind Turbine 2", "Wind Turbine 3"});
        squares[2] = new PlanetField("Mining Planet", 60, 30, new String[]{"Lithium 1", "Lithium 2", "Lithium 3"});
        squares[3] = new PlanetField("Hydro Planet", 60, 30, new String[]{"Water Mill 1", "Water Mill 2", "Water Mill 3"});
        squares[4] = new PlanetField("Space Station", 60, 30, new String[]{"Research & Innovation", "Solar Harvesting", "Eco-habitat Station"});
        squares[5] = new PlanetField("Spaceship", 30, 15, new String[]{"Bio-organic Greenhouse", "Fusion Core Restoration"});
        squares[6] = new Square("Cosmic Void", player -> System.out.println(player.getName() + " entered the Cosmic Void. Nothing happens."));
        squares[7] = new PlanetField("Volcanic Moon", 120, 60, new String[]{"Inferma Prime", "Magma Moon"});
        squares[8] = new PlanetField("Solar Harvesting", 60, 30, new String[]{"Solar panels", "Energy storage banks", "Solar flare management system"});
        squares[9] = new PlanetField("Eco-habitat Station", 60, 30, new String[]{"Hydroponic forms", "Atmospheric recycling unit", "Zero-waste processing lab"});
        squares[10] = new PlanetField("Bio-organic Greenhouse", 30, 15, new String[]{"Seed nursery", "Cross-species genetics", "Bio harvest hub"});
        squares[11] = new PlanetField("Magma Moon", 120, 60, new String[]{"Steam vent tap", "Deep core tap", "Lava flow generator"});
    }

    
    // Retrieves the square at the given position
    public static BoardSpace getSquare(int position) {
        if (position >= 0 && position < TOTAL_SQUARES) {
            return squares[position];
        }
        throw new IllegalArgumentException("Invalid square position: " + position);
    }
	
}
