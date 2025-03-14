/**
 * 
 */
package game;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 */
public class Board {

	/**
	 * Set total number of squares that make up the board.
	 */
	public static final int TOTAL_SQUARES = 12;
	
	// instance variables
    private List<Square> squares;
    
    /**
     * Default constructor where the board is initialised after an ArrayList of squares
     * to be populated is generated.
     */
    public Board() {
    	squares = new ArrayList<Square>(TOTAL_SQUARES);
    	setUpBoard();
    }

    
    /**
     * Creating and setting up the board for each game.
     * NB: actual Squares are accessed as indices 0 through 11, while the position of a
     * Player runs from 1 to 12, so conversion is necessary in methods involving the
     * position of a Player.
     */
    // Need to decide what order we have our squares in so please feel free to play around!
    public void setUpBoard() {
    	
    	// SQUARE 1 - START SQUARE
    	squares.add(new StartSquare()); // name handled in class itself
    	
    	// SQUARES 2, 3, 4 - PLANET AREAS
    	squares.add(new Planet(SquareName.PLANET_1));
    	squares.add(new Planet(SquareName.PLANET_2));
    	squares.add(new Planet(SquareName.PLANET_3));
    	
    	// SQUARES 5, 6 - SPACESHIP AREAS
    	squares.add(new Spaceship(SquareName.SPACESHIP_1));
    	squares.add(new Spaceship(SquareName.SPACESHIP_2));
    	
    	// SQUARE 7 - BLANK SQUARE
    	squares.add(new BlankSquare()); // name handled in class itself
    	
    	// SQUARES 8, 9, 10 - SPACE STATION AREAS
    	squares.add(new SpaceStation(SquareName.SPACE_STATION_1));
    	squares.add(new SpaceStation(SquareName.SPACE_STATION_2));
    	squares.add(new SpaceStation(SquareName.SPACE_STATION_3));
    	
    	// SQUARES 11, 12 - VOLCANIC MOON AREAS
    	squares.add(new VolcanicMoon(SquareName.VOLCANIC_MOON_1));
    	squares.add(new VolcanicMoon(SquareName.VOLCANIC_MOON_2));	

    }
    
    /**
     * Retrieves the Square at a given position between 1 to 12, for a 12-square board.
     * @param position
     * @return
     */
    public Square getSquare(int position) {
        if (position < 1 || position > TOTAL_SQUARES) {
            throw new IllegalArgumentException("Invalid square position: " + position);
        }
        return squares.get(position - 1); // 1-based to 0-based conversion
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
