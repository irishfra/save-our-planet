/**
 * 
 */
package game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public class Board {

	// constants and global variables

	/**
	 * Set total number of squares that make up the board.
	 */
	public static final int TOTAL_SQUARES = 12;
	
	public static final TypewriterEffect typewriter = GameEngine.typewriter;
	
	public static final int DEFAULT_TEXT_DELAY_SPEED = GameEngine.DEFAULT_TEXT_DELAY_SPEED;

	private List<Square> squares;

	/**
	 * Map to track the ownership associated with each of the areas within fields;
	 * enables the tracking of whenever a given Player owns all areas within a field
	 * and can therefore begin developing those areas.
	 */
	private Map<FieldType, List<DevelopableSquare>> fields;

	/**
	 * Default constructor where the board is initialised after an ArrayList of
	 * squares to be populated is generated.
	 */
	public Board() {
		this.squares = new ArrayList<Square>(TOTAL_SQUARES);
		this.fields = new HashMap<>(); // Maps field names to areas
		setUpBoard();
		assignAreasToFields();
	}

	/**
	 * Creating and setting up the board for each game. NB: actual Squares are
	 * accessed as indices 0 through 11, while the position of a Player runs from 1
	 * to 12, so conversion is necessary in methods involving the position of a
	 * Player.
	 */
	// Need to decide what order we have our squares in so please feel free to play
	// around!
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
	 * Groups areas into their appropriate fields.
	 */
	public void assignAreasToFields() {
		for (Square square : squares) {
			if (square instanceof DevelopableSquare developableSquare) {
				FieldType fieldType = developableSquare.getFieldType(); // Get field type (e.g., "Planet")

				// Check if the map already contains this field type
				if (!fields.containsKey(fieldType)) {
					fields.put(fieldType, new ArrayList<>()); // Create a new list for this field type
				}

				fields.get(fieldType).add(developableSquare); // Add the square to the list
			}
		}
	}

	/**
	 * @return the squares
	 */
	public List<Square> getSquares() {
		return squares;
	}

	/**
	 * @return the fields
	 */
	public Map<FieldType, List<DevelopableSquare>> getFields() {
		return fields;
	}

	/**
	 * Retrieves the Square at a given position between 1 to 12, for a 12-square
	 * board.
	 * 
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
	 * 
	 * @param player
	 * @param rollResult
	 */
	public void movePlayer(Player player, int[] rollResult) {
		int oldPosition = player.getPosition();
		int totalRoll = rollResult[0] + rollResult[1];
		
		int newPosition = ((oldPosition + totalRoll - 1) % TOTAL_SQUARES) + 1; // Ensures result is always between 1
																				// and 12
		player.setPosition(newPosition);
		Square landedSquare = getSquare(newPosition);

		typewriter.printWithDelay(
		        player.getDisplayName() + " rolled a " + (rollResult[0]) + " and a " + (rollResult[1]) + " to give " + totalRoll + 
		        ". You have landed on " + landedSquare.getName().getFormattedName() + ".", DEFAULT_TEXT_DELAY_SPEED);
		
		/*
		 * Ensuring Players who pass the starting square are awarded their credits: 1.
		 * If Player wraps around the board (newPosition < oldPosition) 2. If Player
		 * rolls and lands exactly on the starting square (newPosition == 1)
		 */
		if (newPosition < oldPosition || newPosition == 1) {
			passStart(player);
		}
		landedSquare.onLanding(player, this);
		
		// displays the player's resources before their turn
		player.displayPlayerResources();
	}

	/**
	 * Called when a player passes the Start square.
     * Awards Sustainium Credits and triggers Carbon Points Reduction.
	 * 
	 * @param player
	 * @param board
	 */
	public void passStart(Player player) {
		// Awarding SC
		typewriter.printWithDelay("You have passed start!", DEFAULT_TEXT_DELAY_SPEED);
		//player.earnSustainiumCredits(StartSquare.PASSING_START_REWARD);
		
		// Notifying the Player about these awarded credits
//		typewriter.printWithDelay(player.getDisplayName() + ", you passed Start and earned " 
//        + StartSquare.PASSING_START_REWARD + " Sustainium Credits for your conservation efforts!", DEFAULT_TEXT_DELAY_SPEED);
//		
		// Applying carbon points reduction
		player.passStartPassiveIncome(this);
		player.passStartMessageOfResourceChange(this);
		player.passStartCarbonPointsReduction(this); //output message is within method
	}

	/**
	 * AI was heavily used to create this method.
	 * 
	 * @param player
	 * @param field
	 * @return
	 */
	public boolean playerOwnsEntireField(Player player, FieldType field) {
	    if (!fields.containsKey(field)) {
	        // System.out.println("Field " + field.getName() + " does not exist."); // Debug log
	        return false;
	    }

	    List<DevelopableSquare> squaresInField = fields.get(field);
	    for (DevelopableSquare square : squaresInField) {
	        if (!square.isOwnedBy(player)) {
	            // System.out.println(player.getName() + " does NOT own " + square.getName().getName()); // Debug log
	            return false;
	        }
	    }

	    // System.out.println(player.getName() + " owns the entire " + field.getName() + " field!"); // Debug log
	    return true;
	}
	
	/**
	 * 
	 * @param player
	 * @return
	 */
	public OwnableSquare getOwnableSquareAtPlayerPosition(Player player) {
	    Square currentSquare = getSquare(player.getPosition());
	    if (currentSquare instanceof OwnableSquare ownableSquare) {
	        return ownableSquare;
	    }
	    return null;
	}
	
	/**
	 * 
	 * @param player
	 * @return
	 */
	public DevelopableSquare getDevelopableSquareAtPlayerPosition(Player player) {
	    Square currentSquare = getSquare(player.getPosition());
	    if (currentSquare instanceof DevelopableSquare developableSquare) {
	        return developableSquare;
	    }
	    return null;
	}
	
	/**
	 * Logic to ensure that areas can only be developed one level at a time - i.e., all areas
	 * in a field must all reach level 1 before they can start being developed to level 2.
	 * 
	 * AI was heavily used to create this method.
	 * @param square
	 * @return
	 */
	public boolean canDevelopSquareEvenly(DevelopableSquare square) {
	    // Get all squares in the same field (like all "Planet" squares)
	    List<DevelopableSquare> fieldSquares = fields.get(square.getFieldType());
	    
	    // Get the current development level of the square we're checking
	    int currentLevel = square.getDevelopmentLevel();
	    
	    // Check every other square in that field
	    for (DevelopableSquare otherSquare : fieldSquares) {
	        // If ANY other square has a development level lower than this square's level,
	        // it means we cannot develop this one yet (we need to "even out" development)
	        if (otherSquare.getDevelopmentLevel() < currentLevel) {
	            return false; // can't develop this square yet
	        }
	    }
	    
	    // If we finish the loop and haven't returned false, 
	    // it means all other squares are at least at the same level; can develop!
	    return true;
	}

}

