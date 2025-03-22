package game;

/**
 * Represents a Player of the game.
 * 
 * @author shann
 */
public class Player implements Actions {

	// constants
	
	public static final TypewriterEffect typewriter = GameEngine.typewriter;
	
	public static final int DEFAULT_TEXT_DELAY_SPEED = GameEngine.DEFAULT_TEXT_DELAY_SPEED;


	/*
	 * Carbon points toll to be added to Player's Carbon points balance if they do
	 * not have enough Sustainium credits to pay another Player.
	 */
	public static final int CANNOT_PAY_TOLL = 20; // NOT YET IN RULES - MUST BE DECIDED

	/**
	 * Total dice roll a Player must roll to Steal resources from the Owner of a
	 * space they have landed on.
	 */
	public static final int MIN_ROLL_TO_STEAL = 8;

	/**
	 * Amount of credits Player gets if Steal is successful and Owner has enough to
	 * pay.
	 */
	public static final int STEAL_CREDITS = 100;

	/**
	 * Amount of credits Player must pay to Owner if Steal unsuccessful.
	 */
	public static final int STEAL_PENALTY = 50;

	/**
	 * Amount of Carbon points a Player gains if Steal is unsuccessful.
	 */
	public static final int STEAL_CARBON_TAX = 50;

	/**
	 * Percentage of Player's total squares' value to reduce Carbon points by.
	 */
	public static final double START_PERCENTAGE_CP_DEDUCTION = 0.05; //NEEDS ADJUSTED

	/**
	 * Default Square position at which all Players begin the game.
	 */
	public static final int STARTING_POSITION = 1;

	// instance variables
	private String name;
	private PlayerFontColour fontColour;
	private PlayerIcon icon;
	private CarbonPoints carbonPoints;
	private SustainiumCredits credits;
	private int position;
	private int turnOrderRoll;

	/**
	 * Constructor to create a player.
	 * 
	 * @param name - Player enters name at start of game.
	 */
	public Player(String name) {
		this.name = name;
		this.position = STARTING_POSITION; // defaulted to START
		this.credits = new SustainiumCredits();
		this.carbonPoints = new CarbonPoints();
	}

	/**
	 * 
	 * @return
	 */
	public int getTurnOrderRoll() {
	    return turnOrderRoll;
	}

	/**
	 * 
	 * @param roll
	 */
	public void setTurnOrderRoll(int roll) {
	    this.turnOrderRoll = roll;
	}
	/**
	 *
	 * @return name of Player
	 */
	public String getDisplayName() {
		return this.fontColour.getFontColour() + this.name + " " + this.icon.getIconCode()
				+ PlayerFontColour.RESET_COLOUR.getFontColour();
	}

	/**
	 * 
	 * @return
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @return the fontColour
	 */
	public PlayerFontColour getFontColour() {
		return fontColour;
	}

	/**
	 * @param fontColour the fontColour to set
	 */
	public void setFontColour(PlayerFontColour fontColour) {
		this.fontColour = fontColour;
	}

	/**
	 * @return the icon
	 */
	public PlayerIcon getIcon() {
		return icon;
	}

	/**
	 * @param icon the icon to set
	 */
	public void setIcon(PlayerIcon icon) {
		this.icon = icon;
	}

	/**
	 * 
	 * @return Player's position on Board
	 */
	public int getPosition() {
		return position;
	}

	/**
	 * 
	 * @return Player's SustainiumCredits balance
	 */
	public int getCredits() {
		return credits.getBalance();
	}

	/**
	 * 
	 * @return Player's CarbonPoints balance
	 */
	public int getCarbonPoints() {
		return carbonPoints.getBalance();
	}

	/**
	 * Sets Player's position on Board. This will be updated each time a Player
	 * takes a turn.
	 */
	public void setPosition(int newPosition) {
		this.position = newPosition;
	}

	/**
	 * Spending SustainiumCredits.
	 * 
	 * @param amount Player spends
	 */
	public void spendSustainiumCredits(int amount) {
		credits.deduct(amount);
	}

	/**
	 * Earning Sustainium credits.
	 * 
	 * @param amount Player earns
	 */
	public void earnSustainiumCredits(int amount) {
		credits.add(amount);
	}

	/**
	 * Increasing CarbonPoints (bad for the player!)
	 * 
	 * @param amount of Carbon points to add
	 */
	public void increaseCarbonPoints(int amount) {
		carbonPoints.add(amount);
	}

	/**
	 * Decreases CarbonPoints (good for the player!)
	 * 
	 * @param amount of Carbon points to deduct
	 */
	public void decreaseCarbonPoints(int amount) {
		carbonPoints.deduct(amount);

		// Check if carbon points hit 0 (Player wins!)
		if (carbonPoints.getBalance() == 0) {
			System.out.println(this.getDisplayName() + " has reached 0 Carbon Points! 🎉");
			// Trigger game-ending logic
			GameEngine.quitGame(null);
		}
	}
	
	private boolean hasDevelopedThisTurn = false;
	private boolean hasInvestedOrStolenThisTurn = false;

	/**
	 * 
	 * @return
	 */
	public boolean hasDevelopedThisTurn() {
		return hasDevelopedThisTurn;
	}

	public void setHasDevelopedThisTurn(boolean hasDeveloped) {
		this.hasDevelopedThisTurn = hasDeveloped;
	}

	/**
	 * @return the hasInvestedOrStolenThisTurn
	 */
	public boolean isHasInvestedOrStolenThisTurn() {
		return hasInvestedOrStolenThisTurn;
	}

	/**
	 * @param hasInvestedOrStolenThisTurn the hasInvestedOrStolenThisTurn to set
	 */
	public void setHasInvestedOrStolenThisTurn(boolean hasInvestedOrStolenThisTurn) {
		this.hasInvestedOrStolenThisTurn = hasInvestedOrStolenThisTurn;
	}

	/**
	 * Reset at the start of each turn
	 */
	public void resetTurn() {
		this.hasDevelopedThisTurn = false; // 
		this.hasInvestedOrStolenThisTurn = false;
	}

	/**
	 * Player takes a turn.
	 * 
	 * Invokes a method to roll two dice, calculates their total (ranging from 2 to
	 * 12 inclusive), and passes this value to another method to move the Player the
	 * corresponding number of spaces.
	 */
	public void takeTurn(Board board, Dice dice) {
		typewriter.printWithDelay(this.getDisplayName() + " is currently on " + board.getSquare(position).getName().getFormattedName() + ".",
				DEFAULT_TEXT_DELAY_SPEED);

		int[] rollResult = dice.rollDice(); // Roll the dice
		int totalRoll = rollResult[0] + rollResult[1];

		typewriter.printWithDelay(
				this.getDisplayName() + " rolled a " + rollResult[0] + " and a " + rollResult[1] + ": that's " + totalRoll + ".",
				DEFAULT_TEXT_DELAY_SPEED);

		board.movePlayer(this, totalRoll); // Move player on the board
	}

	/**
	 * Method for a Player to buy a square to become owner of it. Square must be
	 * unowned and Player must have enough Sustainium credits to buy it.
	 * 
	 * @param square - the square the player wants to buy.
	 */
	@Override
	public void buyArea(OwnableSquare square, Board board) { // square will be passed in is specific e.g. Spaceship

		if (this.credits.hasEnough(square.getCostToBuy()) && !square.isOwned()) {
			// updating Sustainium credits
			this.spendSustainiumCredits(square.getCostToBuy());
			// set Owner
			square.setOwner(this);
			typewriter.printWithDelay(this.getDisplayName() + " bought " + square.getName().getName(), DEFAULT_TEXT_DELAY_SPEED);

			// if the square is an area, and the Player now owns the entire field
			if(square instanceof DevelopableSquare devSquare) {
				if(board.playerOwnsEntireField(this, devSquare.getFieldType())) {
					typewriter.printWithDelay(this.getDisplayName() + " now owns the entire " + devSquare.getFieldType().getName() + " field!", DEFAULT_TEXT_DELAY_SPEED);
				}
			}
			
		} else {// else - credits not enough
			typewriter.printWithDelay("Sorry, not enough credits, cannot buy.", DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	/**
	 * Method for when a Player lands on a square owned by someone else 
	 * and must pay tax to Owner.
	 * If they have enough Sustainium credits to pay tax, credits are deducted from current Player
	 * and same amount added to Owner.
	 * If they do not have enough Sustainium credits, a Carbon points toll is paid instead. Current
	 * Player gains Carbon points and Owner's Carbon points are decreased equivalently.
	 * 
	 * @param square - the Square that is landed on
	 * @param amount - the calculated tax (handled in OwnableSquare) which is paid
	 */
	@Override
	public void payTax(OwnableSquare square, int amount) {
		// who shall receive the tax
		Player owner = square.getOwner(); // Retrieve owner directly from the square

		if (owner == null) {
			typewriter.printWithDelay("Error: No owner for this square. No tax to pay.", DEFAULT_TEXT_DELAY_SPEED);
			return;
		}

		if (this.credits.hasEnough(amount)) {
			this.spendSustainiumCredits(amount);
			owner.earnSustainiumCredits(amount);
			typewriter.printWithDelay(
					this.getDisplayName() + " paid "
					+ owner.getDisplayName() + " " + amount + " Sustainium Credits in tax.",
					DEFAULT_TEXT_DELAY_SPEED);
		} else {
			cannotPayCredits(owner);
		}
	}

	/**
	 * Allows current Player to invest in a space they have landed on if they have
	 * enough Sustainium credits.
	 * 
	 * Current Player spends Sustainium credits and in return gets a deduction of
	 * Carbon points.
	 * 
	 * Owner of space gets a small amount of Sustainium credits.
	 * 
	 * @param square - square Player has landed on and wants to invest in.
	 */
	@Override
	public boolean investInDevelopment(DevelopableSquare square) {
		Player owner = square.getOwner(); // Retrieve the owner from the square
		int investmentAmount = square.getInvestmentCost(); // logic handled externally

		if (owner == null) {
			typewriter.printWithDelay("Error: No owner for this square. Cannot invest.", DEFAULT_TEXT_DELAY_SPEED);
			return false; // failed investment
		}

		if (this.credits.hasEnough(investmentAmount)) {
			// Player spends SC, which are transferred to the owner
			this.spendSustainiumCredits(investmentAmount);
			owner.earnSustainiumCredits(investmentAmount);

			// Player benefits from a CP discount
			this.decreaseCarbonPoints(square.getInvestmentCarbonPointDeduction());

			typewriter.printWithDelay(
					this.getDisplayName() + " invested " + investmentAmount + 
					" Sustainium credits in " + square.getName().getName(),
					DEFAULT_TEXT_DELAY_SPEED);

			typewriter.printWithDelay(this.getDisplayName() + " receives a Carbon point reduction of: "
					+ square.getInvestmentCarbonPointDeduction(), DEFAULT_TEXT_DELAY_SPEED);
			typewriter.printWithDelay("Owner of square, " + owner.getDisplayName() + ", received " + investmentAmount + " Sustainium Credits.",
					DEFAULT_TEXT_DELAY_SPEED);
			return true; // successful investment
		} else {
			typewriter.printWithDelay("Sorry, not enough credits, cannot invest.", DEFAULT_TEXT_DELAY_SPEED);
			return false; // failed investment
		}
	}

	/**
	 * Player attempts to Steal Sustainium credits from Owner of space they have
	 * landed on by rolling dice.
	 * (NB: Player will land on a Owned (not by them) Space and pay tax, then has option to steal or invest).
	 * 
	 * If successful, credits are transferred. If Owner does not have enough credits
	 * to be stolen, their total balance is stolen.
	 * 
	 * If Steal is unsuccessful, a Sustainium credits penalty and Carbon points tax are paid. If the current player
	 * cannot afford the penalty, method is invoked to pay a Carbon points toll.

	 * If Steal is unsuccessful, a penalty is paid. 
	 * If the current player cannot afford this, method is invoked such that they
	 * take on more Carbon Points as a toll.
	 *
	 * @param target - the Player targeted for the steal.
	 * @param tax    the tax to be paid on a failed steal.
	 */

	@Override
	public void attemptSteal(Player target, OwnableSquare square, Dice dice) {

		// Roll the dice and calculate the total rolled
		int[] diceRolls = dice.rollDice();
		int rollTotal = diceRolls[0] + diceRolls[1];

		// checking if steal successful
		if (rollTotal >= MIN_ROLL_TO_STEAL) {

			typewriter.printWithDelay("You rolled " + rollTotal + ". Steal successful.", DEFAULT_TEXT_DELAY_SPEED);

			if (target.credits.hasEnough(STEAL_CREDITS)) {// if owner enough credits to steal
				this.earnSustainiumCredits(STEAL_CREDITS);
				target.spendSustainiumCredits(STEAL_CREDITS);

				typewriter.printWithDelay(this.getDisplayName() + " successfully stole " + STEAL_CREDITS + " Sustainium Credits from "
						+ target.getDisplayName(), DEFAULT_TEXT_DELAY_SPEED);
			} else { // owner not enough credits to steal
				typewriter.printWithDelay("Sorry " + target.getDisplayName() + " doesn't have that many Sustainium Credits.", DEFAULT_TEXT_DELAY_SPEED);
				typewriter.printWithDelay(this.getDisplayName() + " steals " + target.getDisplayName() + "'s total balance of "
						+ target.getCredits() + " Sustainium Credits.",
						DEFAULT_TEXT_DELAY_SPEED);
			} 
			
		} else { //steal unsuccessful
			
			typewriter.printWithDelay("You rolled " + rollTotal + ". Steal unsuccessful.", DEFAULT_TEXT_DELAY_SPEED);
			typewriter.printWithDelay(getDisplayName() + " must pay " + target.getDisplayName() +
					" amends of " + STEAL_PENALTY
					+ " Sustainium Credits.", DEFAULT_TEXT_DELAY_SPEED);
			if (this.credits.hasEnough(STEAL_PENALTY)) {
				this.spendSustainiumCredits(STEAL_PENALTY);
				target.earnSustainiumCredits(STEAL_PENALTY);
				typewriter.printWithDelay("Payment of penalty complete.", DEFAULT_TEXT_DELAY_SPEED);
			} else {
				this.cannotPayCredits(target);
			}

			typewriter.printWithDelay(this.getDisplayName() + " must also take on " + STEAL_CARBON_TAX + " Carbon Points from "
					 + target.getDisplayName() + " for reckless resource siphoning.", DEFAULT_TEXT_DELAY_SPEED);
			this.increaseCarbonPoints(STEAL_CARBON_TAX);
		}
	}

	/**
	 * If current Player needs to pay another Player Sustainium credits but they do
	 * not have enough, a Carbon points toll is payed instead. Current Player gains
	 * Carbon points and Owner's Carbon points are decreased equivalently.
	 * 
	 * @param owner - Player who owns square landed on.
	 */

	public void cannotPayCredits(Player owner) {
		typewriter.printWithDelay(getDisplayName() + " doesn't have enough credits to pay!", DEFAULT_TEXT_DELAY_SPEED);
		typewriter.printWithDelay("You must take on a penalty of " + CANNOT_PAY_TOLL + " Carbon Points.", DEFAULT_TEXT_DELAY_SPEED);
		this.increaseCarbonPoints(CANNOT_PAY_TOLL);
		owner.decreaseCarbonPoints(CANNOT_PAY_TOLL);
		typewriter.printWithDelay(getDisplayName() + " took on " + CANNOT_PAY_TOLL + " Carbon Points from "
				+ owner.getDisplayName() + " for failing to pay.",
				DEFAULT_TEXT_DELAY_SPEED);
	}


	/**
	 * shows player options for font colour
	 * 
	 * @param player
	 */
	public void choosePlayerFontColour() {

		StringBuilder message = new StringBuilder();
		message.append("Please choose font colour for " + this.getName() + ":\n");
		message.append("1. Pink\n");
		message.append("2. Yellow\n");
		message.append("3. Orange\n");
		message.append("4. Green");

		int choice = GameEngine.promptForValidInt(message.toString(), 1, 4, GameEngine.sc);

		// Assign colour based on choice
		switch (choice) {
		case 1:
			this.fontColour = PlayerFontColour.PINK;
			break;
		case 2:
			this.fontColour = PlayerFontColour.YELLOW;
			break;
		case 3:
			this.fontColour = PlayerFontColour.ORANGE;
			break;
		case 4:
			this.fontColour = PlayerFontColour.GREEN;
			break;
		default:
			this.fontColour = PlayerFontColour.RESET_COLOUR;
		}
	}

	/**
	 * shows player options for icon
	 * 
	 * @param player
	 */
	public void choosePlayerIcon() {

		StringBuilder message = new StringBuilder();
		message.append("Please select Unicode icon for " + this.getName() + ":\n");
		message.append("1. Rocket " + PlayerIcon.ROCKET.getIconCode() + "\n");
		message.append("2. Alien " + PlayerIcon.ALIEN.getIconCode() + "\n");
		message.append("3. Star " + PlayerIcon.STAR.getIconCode() + "\n");
		message.append("4. Comet " + PlayerIcon.COMET.getIconCode());

		int choice = GameEngine.promptForValidInt(message.toString(), 1, 4, GameEngine.sc);

		// Assign icon based on choice
		switch (choice) {
		case 1:
			this.icon = PlayerIcon.ROCKET;
			break;
		case 2:
			this.icon = PlayerIcon.ALIEN;
			break;
		case 3:
			this.icon = PlayerIcon.STAR;
			break;
		case 4:
			this.icon = PlayerIcon.COMET;
			break;
		default:
			this.icon = PlayerIcon.ROCKET;

		}

	}
	
	
	/**
	 * Displays the current player's information, including their credits, carbon points, position,
	 * and a list of owned squares with their development levels and names.
	 * 
	 * @param board
	 */
	public void displayPlayerInfo(Board board) {
		// Display player's basic information
	    System.out.println("--- Player Info ---");
	    System.out.println("Credits: " + this.getCredits());
	    System.out.println("Carbon Points: " + this.getCarbonPoints());
	    System.out.println("Position: " + this.getPosition());

	    // Display owned squares, their development levels, and development names
	    System.out.println("Owned Squares:");
	    boolean hasOwnedSquares = false;
	    for (Square square : board.getSquares()) {
	    	
	    	// Check if the square is ownable and owned by the current player
	        if (square instanceof OwnableSquare ownableSquare && ownableSquare.isOwnedBy(this)) {
	            String developmentLevel = "N/A";	// Default development level for non-developable squares
	            String developmentName = "N/A";		// Default development name for non-developable squares
	            String currentValue = "N/A"; 		// Default value for an owned square
	            
	         // If the square is developable, retrieve its development level and name
	            if (square instanceof DevelopableSquare developableSquare) {
	                developmentLevel = String.valueOf(developableSquare.getDevelopmentLevel());
	                developmentName = developableSquare.getDevelopmentName(); // Get development name
	                currentValue = String.valueOf(developableSquare.getTotalDevelopmentValue()); // its total value
	            }
	            // Display the square's name, cost, development level, and development name
	            System.out.println("- " + ownableSquare.getName().getName() + " (Value: " + currentValue + 
	            		", Development Level: "+ developmentLevel + ", Development Name: " + developmentName + ")");
	            hasOwnedSquares = true;
	        }
	    }
	    // If the player owns no squares, display "None"
	    if (!hasOwnedSquares) {
	        System.out.println("None");
	    }
	}

	/**
	 * Giving a Player a Carbon point reduction when they pass Start Square.
	 * Value is calculated as a percentage of the total value of all their owned fields.
	 */
	public void passStartCarbonPointsReduction(Board board) {
		// Variable to hold total value of all owned squares
		double totalValue = 0;
		
		// Checking each square on board to see which ones Player owns.
		for (Square square : board.getSquares()) {
			if (square instanceof OwnableSquare ownableSquare && ownableSquare.isOwnedBy(this)) {
				// Adds JUST the cost of buying this square
				totalValue += ownableSquare.getCostToBuy(); 
			} else {
				// But if the square is also developable, this calculation is done separately
				if(square instanceof DevelopableSquare developableSquare &&
						developableSquare.isOwnedBy(this)) {
					// total dev value also contains cost to buy
					totalValue += developableSquare.getTotalDevelopmentValue();
				}	
			}
		}
	
		// Calculate carbon points reduction as a percentage of the total value
		int carbonPointsReduction = (int)(totalValue * START_PERCENTAGE_CP_DEDUCTION);
		// Update the player's carbon points
		this.decreaseCarbonPoints(carbonPointsReduction);
	
		// Notify the player
		System.out.println(this.getDisplayName() + ", your Carbon Points have been reduced by " 
			+ carbonPointsReduction + " points!\nNew balance: " + this.getCarbonPoints() + " Carbon Points.");
	}
	
	/**
	 * 
	 */
	public void displayPlayerResources() {
		typewriter.printWithDelay(this.getDisplayName() + ", you have:", DEFAULT_TEXT_DELAY_SPEED);
		typewriter.printWithDelay(this.getCarbonPoints() + " Carbon Points", DEFAULT_TEXT_DELAY_SPEED);
		typewriter.printWithDelay(this.getCredits() + " Sustainium Credits", DEFAULT_TEXT_DELAY_SPEED);
	}
	
}
