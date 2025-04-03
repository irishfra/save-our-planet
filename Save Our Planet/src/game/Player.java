package game;


/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 * 
 * Represents a Player of the game.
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
	public static final int MIN_ROLL_TO_STEAL = 5;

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
	//no longer needed 
	//public static final double START_PERCENTAGE_CP_DEDUCTION = 0.05; // NEEDS ADJUSTED

	/**
	 * reward for passing start
	 */
	public static final int BASE_PASS_START_VALUE = 50;
	
	/**
	 * starting bonus per player's developed area
	 */
	public static int BONUS_PER_DEVELOPMENT = 5;
	
	/**
	 * reward for current player
	 */
	public static final int SUCCESSFUL_STEAL_PLAYER_CARBON_DECREASE = 30;
	
	/**
	 *penalty for target 
	 */
	public static final int SUCCESSFUL_STEAL_TARGET_CARBON_INCREASE = 20;
	
	/**
	 * penalty for current player
	 */
	public static final int UNSUCCESSFUL_STEAL_PLAYER_CARBON_INCREASE = 40;
	
	/**
	 * reward for target
	 */
	public static final int UNSUCCESSFUL_STEAL_TARGET_CARBON_DECREASE = 10;
	
	public static final int CARBON_REDUCTION_PER_DEV_CHEAP = 5;
	public static final int CARBON_REDUCTION_PER_DEV_MODERATE = 10;
	public static final int CARBON_REDUCTION_PER_DEV_EXPENSIVE = 15;
	
	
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
		typewriter.printWithDelay(this.getDisplayName() + " is currently on "
				+ board.getSquare(position).getName().getFormattedName() + ".\n", DEFAULT_TEXT_DELAY_SPEED);

		int[] rollResult = dice.rollDice(); // Roll the dice

		board.movePlayer(this, rollResult); // Move player on the board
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
			typewriter.printWithDelay(this.getDisplayName() + " bought " + square.getName().getName(),
					DEFAULT_TEXT_DELAY_SPEED);

			// if the square is an area, and the Player now owns the entire field
			if (square instanceof DevelopableSquare devSquare) {
				if (board.playerOwnsEntireField(this, devSquare.getFieldType())) {
					typewriter.printWithDelay(this.getDisplayName() + " now owns the entire "
							+ devSquare.getFieldType().getName() + " field!", DEFAULT_TEXT_DELAY_SPEED);
				}
			}

		//Print players resource balance
		System.out.println();
		this.displayPlayerResources();
		System.out.println();

		} else {// else - credits not enough
			typewriter.printWithDelay("Sorry, not enough credits, cannot buy.", DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	/**
	 * Method for when a Player lands on a square owned by someone else and must pay
	 * tax to Owner. If they have enough Sustainium credits to pay tax, credits are
	 * deducted from current Player and same amount added to Owner. If they do not
	 * have enough Sustainium credits, a Carbon points toll is paid instead. Current
	 * Player gains Carbon points and Owner's Carbon points are decreased
	 * equivalently.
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
			typewriter.printWithDelay(this.getDisplayName() + " paid " + owner.getDisplayName() + " " + amount
					+ " Sustainium Credits in tax.", DEFAULT_TEXT_DELAY_SPEED);

			//Print players resource balance
			System.out.println();
			owner.displayPlayerResources();
			System.out.println();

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

		// Calculate the investment cost (25% of the tax value)
		int investmentAmount = square.getInvestmentCost();

		if (owner == null) {
			typewriter.printWithDelay("Error: No owner for this square. Cannot invest.", DEFAULT_TEXT_DELAY_SPEED);
			return false; // Failed investment
		}

		if (this.credits.hasEnough(investmentAmount)) {
			// Player spends credits, which are transferred to the owner
			this.spendSustainiumCredits(investmentAmount);
			owner.earnSustainiumCredits(investmentAmount);

			// Carbon point adjustments for both investor and owner
			int carbonDeduction = 15; // Fixed carbon deduction for both parties
			this.decreaseCarbonPoints(carbonDeduction); // Investor loses -15 carbon points
			owner.decreaseCarbonPoints(carbonDeduction); // Owner loses -15 carbon points

			// Notify the players
			typewriter.printWithDelay(this.getDisplayName() + " invested " + investmentAmount
					+ " Sustainium Credits in " + square.getName().getFormattedName() + ".", DEFAULT_TEXT_DELAY_SPEED);

			typewriter.printWithDelay(
					this.getDisplayName() + " lost " + carbonDeduction + " Carbon Points.",
					DEFAULT_TEXT_DELAY_SPEED);

			typewriter.printWithDelay(
					"Owner of square, " + owner.getDisplayName() + ", received " + investmentAmount
							+ " Sustainium Credits and also loses " + carbonDeduction + " Carbon Points.",
					DEFAULT_TEXT_DELAY_SPEED);

			//Print players resource balance
			System.out.println();
			this.displayPlayerResources();
			owner.displayPlayerResources();
			System.out.println();

			return true; // Successful investment
		} else {
			typewriter.printWithDelay("Sorry, not enough credits, cannot invest.", DEFAULT_TEXT_DELAY_SPEED);
			return false; // Failed investment
		}
	}

	/**
	 * Player attempts to Steal Sustainium credits from Owner of space they have
	 * landed on by rolling dice. (NB: Player will land on a Owned (not by them)
	 * Space and pay tax, then has option to steal or invest).
	 * 
	 * If successful, credits are transferred. If Owner does not have enough credits
	 * to be stolen, their total balance is stolen.
	 * 
	 * If Steal is unsuccessful, a Sustainium credits penalty and Carbon points tax
	 * are paid. If the current player cannot afford the penalty, method is invoked
	 * to pay a Carbon points toll.
	 * 
	 * If Steal is unsuccessful, a penalty is paid. If the current player cannot
	 * afford this, method is invoked such that they take on more Carbon Points as a
	 * toll.
	 *
	 * @param target - the Player targeted for the steal.
	 * @param tax    the tax to be paid on a failed steal.
	 */

	@Override
	public void attemptSteal(Player target, OwnableSquare square, Dice dice) {
		// Roll the dice and calculate the total rolled
		int[] diceRolls = dice.rollDice();
		int rollTotal = diceRolls[0] + diceRolls[1];

		// Calculate the tax value (50% of the current development value)
		int taxValue = square.getLandingCost();

		// Check if steal is successful
		if (rollTotal >= MIN_ROLL_TO_STEAL) { // Successful steal
			typewriter.printWithDelay("You rolled " + rollTotal + ". Steal successful.", DEFAULT_TEXT_DELAY_SPEED);

			// Thief gains 100% of the tax value
			if (target.getCredits() >= taxValue) {
				this.earnSustainiumCredits(taxValue);
				target.spendSustainiumCredits(taxValue);

				typewriter.printWithDelay(this.getDisplayName() + " successfully stole " + taxValue
						+ " Sustainium Credits from " + target.getDisplayName(), DEFAULT_TEXT_DELAY_SPEED);

			} else { // Owner doesn't have enough credits to steal
				this.earnSustainiumCredits(target.getCredits());
				typewriter.printWithDelay("Sorry, " + target.getDisplayName() + " doesn't have enough credits.",
						DEFAULT_TEXT_DELAY_SPEED);
				typewriter.printWithDelay(this.getDisplayName() + " steals " + target.getDisplayName()
						+ "'s total balance of " + target.getCredits() + " Sustainium Credits.",
						DEFAULT_TEXT_DELAY_SPEED);
				target.spendSustainiumCredits(target.getCredits());
			}

			// Carbon point adjustments for successful steal
			this.decreaseCarbonPoints(SUCCESSFUL_STEAL_PLAYER_CARBON_DECREASE); // Thief loses -30 carbon points (reward)
			target.increaseCarbonPoints(SUCCESSFUL_STEAL_TARGET_CARBON_INCREASE); // Owner gains +20 carbon points (penalty)

			typewriter.printWithDelay(this.getDisplayName() + " loses 30 Carbon Points for the successful steal.",
					DEFAULT_TEXT_DELAY_SPEED);
			typewriter.printWithDelay(target.getDisplayName() + " gains 20 Carbon Points as a penalty.",
					DEFAULT_TEXT_DELAY_SPEED);

		} else { // Failed steal
			typewriter.printWithDelay("You rolled " + rollTotal + ". Steal unsuccessful.", DEFAULT_TEXT_DELAY_SPEED);

			// Thief pays 50% of the tax value to the owner
			int penalty = (int) (taxValue * 0.5);
			typewriter.printWithDelay(this.getDisplayName() + " must pay " + target.getDisplayName() + " a penalty of "
					+ penalty + " Sustainium Credits.", DEFAULT_TEXT_DELAY_SPEED);

			if (this.getCredits() >= penalty) {
				this.spendSustainiumCredits(penalty);
				target.earnSustainiumCredits(penalty);
				typewriter.printWithDelay("Payment of penalty complete.", DEFAULT_TEXT_DELAY_SPEED);
			} else {
				this.cannotPayCredits(target); // Handle insufficient credits
			}

			// Carbon point adjustments for failed steal
			this.increaseCarbonPoints(UNSUCCESSFUL_STEAL_PLAYER_CARBON_INCREASE); // Thief gains +40 carbon points (penalty)
			target.decreaseCarbonPoints(UNSUCCESSFUL_STEAL_TARGET_CARBON_DECREASE); // Owner loses -10 carbon points (compensation)

			typewriter.printWithDelay(
					this.getDisplayName() + " gains 40 Carbon Points as a penalty for the failed steal.",
					DEFAULT_TEXT_DELAY_SPEED);
			typewriter.printWithDelay(target.getDisplayName() + " loses 10 Carbon Points as compensation.",
					DEFAULT_TEXT_DELAY_SPEED);
		}

		//Print players resource balance
		System.out.println();
		this.displayPlayerResources();
		target.displayPlayerResources();
		System.out.println();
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
		typewriter.printWithDelay("You must take on a penalty of " + CANNOT_PAY_TOLL + " Carbon Points.",
				DEFAULT_TEXT_DELAY_SPEED);
		typewriter.printWithDelay(getDisplayName() + " took on " + CANNOT_PAY_TOLL + " Carbon Points from "
				+ owner.getDisplayName() + " for failing to pay.", DEFAULT_TEXT_DELAY_SPEED);

		this.increaseCarbonPoints(CANNOT_PAY_TOLL);
		owner.decreaseCarbonPoints(CANNOT_PAY_TOLL);

		//Print players resource balance
		System.out.println();
		this.displayPlayerResources();
		owner.displayPlayerResources();
		System.out.println();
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
		message.append("4. Green\n");
		message.append("5. Blue\n");
		message.append("6. Red\n");
		message.append("7. Cyan\n");
		message.append("8. Purple");

		int choice = GameEngine.promptForValidInt(message.toString(), 1, 8, GameEngine.sc);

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
		case 5:
			this.fontColour = PlayerFontColour.BLUE;
			break;
		case 6:
			this.fontColour = PlayerFontColour.RED;
			break;
		case 7:
			this.fontColour = PlayerFontColour.CYAN;
			break;
		case 8:
			this.fontColour = PlayerFontColour.PURPLE;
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
	 * Displays the current player's information, including their credits, carbon
	 * points, position, and a list of owned squares with their development levels
	 * and names.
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
				String developmentLevel = "N/A"; // Default development level for non-developable squares
				String developmentName = "N/A"; // Default development name for non-developable squares
				String currentValue = "N/A"; // Default value for an owned square

				// If the square is developable, retrieve its development level and name
				if (square instanceof DevelopableSquare developableSquare) {
					developmentLevel = String.valueOf(developableSquare.getDevelopmentLevel());
					developmentName = developableSquare.getDevelopmentName(); // Get development name
					currentValue = String.valueOf(developableSquare.getTotalDevelopmentValue()); // its total value
				}
				// Display the square's name, cost, development level, and development name
				System.out.println("- " + ownableSquare.getName().getName() + " (Value: " + currentValue
						+ ", Development Level: " + developmentLevel + ", Development Name: " + developmentName + ")");
				hasOwnedSquares = true;
			}
		}
		// If the player owns no squares, display "None"
		if (!hasOwnedSquares) {
			System.out.println("None");
		}
	}
	
	public int getTotalNumberOfDevelopments(Board board) {

		int totalDevelopmentLevels = 0;
		for (Square square : board.getSquares()) {
		    if (square instanceof DevelopableSquare developableSquare && developableSquare.isOwnedBy(this)) {
		        totalDevelopmentLevels += developableSquare.getDevelopmentLevel(); 
		    }
		}
		return totalDevelopmentLevels;
		}
		
	

	/**
	 * Giving a Player a Carbon point reduction when they pass Start Square. Value
	 * is calculated as a percentage of the total value of all their owned fields.
	 */
	public int passStartCarbonPointsReduction(Board board) {
		// Variable to hold total carbon points reduction
		int totalCarbonReduction = 0;

		// Iterate through each square on the board
		for (Square square : board.getSquares()) {
			// Check if the square is owned by the player
			if (square instanceof DevelopableSquare developableSquare && developableSquare.isOwnedBy(this)) {
				// Get the field type of the square
				FieldType fieldType = developableSquare.getFieldType();

				// Get the development level of the square
				int developmentLevel = developableSquare.getDevelopmentLevel();

				// Calculate carbon reduction based on field type and development level
				switch (fieldType) {
				case SPACESHIP: // Cheap field
					totalCarbonReduction += (5 * developmentLevel); // -5 per level
					break;
				case SPACE_STATION:  // Moderate field
				case PLANET:// Moderate field
					totalCarbonReduction += (10 * developmentLevel); // -10 per level
					break;
				case VOLCANIC_MOON: // Expensive field
					totalCarbonReduction += (15 * developmentLevel); // -15 per level
					break;
				default:
					// Handle unexpected field types (if any)
					break;
				}
			}
		}
		// Update the player's carbon points
		this.decreaseCarbonPoints(totalCarbonReduction);
		return totalCarbonReduction;
		
//		// Notify the player
//		System.out.println(this.getDisplayName() + ", your Carbon Points have been reduced by " + totalCarbonReduction
//				+ " points!\nNew balance: " + this.getCarbonPoints() + " Carbon Points.");
	}

	public int passStartPassiveIncome(Board board) {

		// Bonus income per developed area (e.g., 10 credits per developed area)
		//int bonusPerDevelopedArea = 5;
		int developedAreasCount = getTotalNumberOfDevelopments(board);
		// Count the number of developed areas the player owns

		// Calculate total passive income
		int incomeFromPassingStart = BONUS_PER_DEVELOPMENT * developedAreasCount;

		// Add the passive income to the player's credits
		this.earnSustainiumCredits(incomeFromPassingStart+BASE_PASS_START_VALUE);
		return incomeFromPassingStart;

		// Notify the player
//		typewriter.printWithDelay(this.getDisplayName() + " receives passive income of " + totalPassiveIncome
//				+ " Sustainium Credits (" + BASE_PASS_START_VALUE + " base + " + (BONUS_PER_DEVELOPMENT * developedAreasCount)
//				+ " from " + developedAreasCount + " developed areas).", DEFAULT_TEXT_DELAY_SPEED);
	}


	public void passStartMessageOfResourceChange(Board board) {
		// whether an 's' is needed
		String developmentOrDevelopments = getTotalNumberOfDevelopments(board) > 1 || getTotalNumberOfDevelopments(board)== 0 ? "development levels" : "development level";
		
		String passStartMessage = "From your "+getTotalNumberOfDevelopments(board)+" " + developmentOrDevelopments +
		" you've decreased your Carbon Points by "+passStartCarbonPointsReduction(board)+ "\nand gained "
				+passStartPassiveIncome(board)+" Sustainium Credits\n"+
				"The Galactic Conservation HQ also grants you "+BASE_PASS_START_VALUE+" credits to aid you!";
		typewriter.printWithDelay(passStartMessage, DEFAULT_TEXT_DELAY_SPEED);
		
	}
	
	/**
	 * 
	 */
	public void displayPlayerResources() {
		typewriter.printWithDelay("\n"+this.getDisplayName() + " you have:   " +this.getCarbonPoints() + " Carbon Points   |  "+this.getCredits() + " Sustainium Credits", DEFAULT_TEXT_DELAY_SPEED);
	}

}
