/**
 * 
 */
package game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 */
public class Board {

	// constants and global variables

	/**
	 * Set total number of squares that make up the board.
	 */
	public static final int TOTAL_SQUARES = 12;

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
		
		Planet windPlanet = new Planet(SquareName.PLANET_1);
		windPlanet.setDevelopmentNames("Basic Turbine", "Efficient Wind Turbine", "Wind Farm", "Cyclone Core Plant");
		squares.add(windPlanet);
		
		Planet miningPlanet = new Planet(SquareName.PLANET_2);
		miningPlanet.setDevelopmentNames("Small Lithium Mining Operation", "Improved Lithium Mining Facility", "Advanced Lithium Extraction", "Eco Core Extraction");
		squares.add(miningPlanet);
		
		Planet hydroPlanet = new Planet(SquareName.PLANET_3);
		hydroPlanet.setDevelopmentNames("Water Mill", "Hydro Plant", "Hydro Facility", "Ocean Force Generator");
		squares.add(hydroPlanet);

		// SQUARES 5, 6 - SPACESHIP AREAS
		Spaceship bioOrganic = new Spaceship(SquareName.SPACESHIP_1);
		bioOrganic.setDevelopmentNames("Seed Nursery", "Cross-Species Genetics", "Bio-Harvest Hub", "Terra Bloom");
		squares.add(bioOrganic);
		
		Spaceship fusionCore = new Spaceship(SquareName.SPACESHIP_2);
		fusionCore.setDevelopmentNames("Plasma Flow Stabiliser", "Core Rebuild", "Stellar Fusion List", "Novacore Powerplant");
		squares.add(fusionCore);

		// SQUARE 7 - BLANK SQUARE
		squares.add(new BlankSquare()); // name handled in class itself

		// SQUARES 8, 9, 10 - SPACE STATION AREAS
		SpaceStation researchInno = new SpaceStation(SquareName.SPACE_STATION_1);
		researchInno.setDevelopmentNames("Green Nano-Tech Lab", "AI Climate Control Centre", "Quantum Resource Synthesiser", "Future Energy Nexus");
		squares.add(researchInno);
		
		SpaceStation solar = new SpaceStation(SquareName.SPACE_STATION_2);
		solar.setDevelopmentNames("Solar Panels", "Energy Storage Batteries", "Solar Flare Management System", "Solar Energy Command Hub");
		squares.add(solar);
		
		SpaceStation eco = new SpaceStation(SquareName.SPACE_STATION_3);
		eco.setDevelopmentNames("Hydroponic Farms", "Atmospheric Regulator", "Zero Waste Processing Lab", "Sustainable Ecosphere Complex");
		squares.add(eco);

		// SQUARES 11, 12 - VOLCANIC MOON AREAS
		VolcanicMoon inferna = new VolcanicMoon(SquareName.VOLCANIC_MOON_1);
		inferna.setDevelopmentNames("Pyrovolt Reactor", "Volcanic Engine", "Sulphur Vent Harvestor", "Molten Grid Array");
		squares.add(inferna);
		
		VolcanicMoon magma = new VolcanicMoon(SquareName.VOLCANIC_MOON_2);
		magma.setDevelopmentNames("Steam Vent Trap", "Deep Core Tap", "Lava Flow Generator", "Magma Core Matrix");
		squares.add(magma);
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
	public void movePlayer(Player player, int rollResult) {
		int oldPosition = player.getPosition();
		int newPosition = ((oldPosition + rollResult - 1) % TOTAL_SQUARES) + 1; // Ensures result is always between 1
																				// and 12
		player.setPosition(newPosition);
		Square landedSquare = getSquare(newPosition);

		/*
		 * Ensuring Players who pass the starting square are awarded their credits: 1.
		 * If Player wraps around the board (newPosition < oldPosition) 2. If Player
		 * rolls and lands exactly on the starting square (newPosition == 1)
		 */
		if (newPosition < oldPosition || newPosition == 1) {
			passStart(player);
		}
		landedSquare.onLanding(player, this);
	}

	/**
	 * 
	 * @param player
	 * @param board
	 */
	public void passStart(Player player) {
		player.earnSustainiumCredits(StartSquare.PASSING_START_REWARD);
	}

	/**
	 * 
	 * @param player
	 * @param field
	 * @return
	 */
	public boolean playerOwnsEntireField(Player player, FieldType field) {
		if (!fields.containsKey(field))
			return false; // If the field doesn't exist, return false

		// Step 2: Retrieve the list of DevelopableSquares in this field
		List<DevelopableSquare> squaresInField = fields.get(field);

		// Step 3: Iterate over each square and check if the player owns it
		for (DevelopableSquare square : squaresInField) {
			if (!square.isOwnedBy(player)) {
				// System.out.println(player.getName() + " does NOT own " + square.getName());
				return false; // If even one square is not owned, return false
			}
		}

		// Step 4: If we reach here, the player owns ALL squares in the field
		System.out.println(player.getName() + " owns the entire " + field.getName() + " field!");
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

}
