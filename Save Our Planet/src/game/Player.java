package game;

/**
 * Represents a Player of the game.
 * @author shann
 */
public class Player implements Actions {
	
	// constants
	
	/*
	 * Carbon points toll to be added to Player's Carbon points balance if they do not have
	 * enough Sustainium credits to pay another Player.
	 */
	public static final int CANNOT_PAY_TOLL = 20; // NOT YET IN RULES - MUST BE DECIDED
	
	/**
	 * Total dice roll a Player must roll to Steal resources from the Owner of a space 
	 * they have landed on.
	 */
	public static final int MIN_ROLL_TO_STEAL = 8;
	
	/**
	 * Amount of credits Player gets if Steal is successful and Owner has enough to pay.
	 */
	public static final int STEAL_CREDITS = 100;
	
	/**
	 * Amount of credits Player must pay to Owner if Steal unsuccessful. 
	 */
	public static final int STEAL_PENALTY = 50;

	
	//instance variables
	private String name;
	private CarbonPoints carbonPoints;
	private SustainiumCredits credits;
	private int position;
	
	
	/**
	 * Constructor to create a player.
	 * 
	 * @param name - Player enters name at start of game.
	 */
	public Player(String name) {
		this.name = name;
		this.position = 1; // defaulted to START
		this.credits = new SustainiumCredits();
		this.carbonPoints = new CarbonPoints();
	}

	/**
	 *
	 * @return name of Player
	 */
	public String getName() {
		return name;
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
	 * Sets Player's position on Board.
	 * This will be updated each time a Player takes a turn.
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
   }

	/**
	 * Player takes a turn.
	 * 
	 * Invokes a method to roll two dice, calculates their total (ranging from 2 to 12 inclusive), 
	 * and passes this value to another method to move the Player the corresponding number of spaces.
	 */
	public void takeTurn(Board board, Dice dice) {
		 this.displayPlayerInfo(board);	//displays player info at start of the turn
		System.out.println(this.getName() + " is currently on " + board.getSquare(position).getName().getFormattedName() + ".");
		
	    int[] rollResult = dice.rollDice(); // Roll the dice
	    int totalRoll = rollResult[0] + rollResult[1];

	    System.out.println(name + " rolled a " + rollResult[0] + " and a " + rollResult[1] + ", that's " + totalRoll + ".");

	    board.movePlayer(this, totalRoll); // Move player on the board
	}
	

	/**
	 * Method for a Player to buy a square to become owner of it.
	 * Square must be unowned and Player must have enough Sustainium credits to buy it.
	 * 
	 * @param square - the square the player wants to buy.
	 */
	@Override
	public void buyArea(OwnableSquare square) { //square will be passed in is specific e.g. Spaceship
		
			if (this.credits.hasEnough(square.getCostToBuy()) && !square.isOwned()) { 
				//updating Sustainium credits
				this.spendSustainiumCredits(square.getCostToBuy());	
				//set Owner
				square.setOwner(this);
				System.out.println(this.name + " bought " + square.getName().getName());
			} else {//else - credits not enough
				System.out.println("Sorry, not enough credits, cannot buy.");
			}
	} 
	
	/**
	 * Method for when a Player lands on a square owned by someone else 
	 * and must pay tax to Owner.
	 * If they have enough Sustainium credits to pay tax, credits are deducted from current Player
	 * and same amount added to Owner.
	 * If they do not have enough Sustainium credits, a Carbon points toll is payed instead. Current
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
	        System.out.println("Error: No owner for this square. No tax to pay.");
	        return;
	    }

	    if (this.credits.hasEnough(amount)) {
	        this.spendSustainiumCredits(amount);
	        owner.earnSustainiumCredits(amount);
	        System.out.println(this.getName() + " landed on " + square.getName().getName() + " owned by " + owner.getName() + " and paid " + amount + " credits in fees.");
	    } else { 
	        cannotPay(owner, carbonPoints, CANNOT_PAY_TOLL);
	    }
	}
	
	/**
	 * Allows current Player to invest in a space they have landed on if they have enough Sustainium credits.
	 * 
	 * Current Player spends Sustainium credits and in return gets a deduction of Carbon points.
	 * 
	 * Owner of space gets a small amount of Sustainium credits.
	 * 
	 * @param square - square Player has landed on and wants to invest in.
	 */
	@Override 
	public void investInDevelopment(DevelopableSquare square) { 
	    Player owner = square.getOwner(); // Retrieve the owner from the square
	    int investmentAmount = square.getInvestmentCost(); // logic handled externally

	    if (owner == null) {
	        System.out.println("Error: No owner for this square. Cannot invest.");
	        return;
	    }

	    if (this.credits.hasEnough(investmentAmount)) {
	    	// Player spends SC, which are transferred to the owner
	        this.spendSustainiumCredits(investmentAmount);
	        owner.earnSustainiumCredits(investmentAmount); 
	        
	        // Player benefits from a CP discount
	        this.decreaseCarbonPoints(square.getInvestmentCarbonPointDeduction());

	        System.out.println(name + " invested " + investmentAmount + " Sustainium credits in " + square.getName());
	        System.out.println(name + " receives a Carbon point reduction of: " + square.getInvestmentCarbonPointDeduction());
	        System.out.println("Owner of square, " + owner.getName() + ", received " + investmentAmount + " Sustainium credits.");
	    } else {
	        System.out.println("Sorry, not enough credits, cannot invest.");
	    }
	}

	/**
	 * Player attempts to Steal Sustainium credits from Owner of space they have landed on by rolling dice.
	 * 
	 * If successful, credits are transferred.
     * If Owner does not have enough credits to be stolen, their total balance is stolen.
     * 
	 * If Steal is unsuccessful, a penalty and tax are paid. 
	 * If the current player cannot afford the penalty, method is invoked to pay a Carbon points toll.
	 *
	 * @param target - the Player targeted for the steal.
	 * @param tax the tax to be paid on a failed steal.
	 */

	@Override 
	public void attemptSteal(Player target, OwnableSquare square, Dice dice) {
		
		//Roll the dice and calculate the total rolled
		int[] diceRolls = dice.rollDice();
		int rollTotal = diceRolls[0] + diceRolls[1];
		    
		//checking if steal successful
		if (rollTotal >= MIN_ROLL_TO_STEAL) {
			
			System.out.println("You rolled " + rollTotal + ". Steal successful.");
			
			if (target.credits.hasEnough(STEAL_CREDITS)) {//if owner enough credits to steal
				this.earnSustainiumCredits(STEAL_CREDITS);
				target.spendSustainiumCredits(STEAL_CREDITS);
				System.out.println(this.name + " successfully stole " + STEAL_CREDITS 
						+ " Sustainium credits from " + target.getName());
			} else { //owner not enough credits to steal
				System.out.println("Sorry " + target.getName() +" doesn't have that many Sustainium credits.");
				System.out.println(this.name + " steals "+ target.getName() + "'s total balance of " 
				+ target.getCredits() + " Sustainium credits.");
			}
			
		} else { //steal unsuccessful
			// extracting the normal tax to be paid for that square as a fine
			//int tax = square.getLandingCost();
			
			System.out.println("You rolled " + rollTotal + ". Steal unsuccessful.");
			System.out.println(this.name + " must pay " + target.getName() + " a penalty of " + STEAL_PENALTY
					 + " Sustainium Credits.");
			
			if (this.credits.hasEnough(STEAL_PENALTY)) {
				this.spendSustainiumCredits(STEAL_PENALTY);
				target.earnSustainiumCredits(STEAL_PENALTY);
				System.out.println("Payment of penalty complete.");
			} else {
			this.cannotPay(target, carbonPoints, CANNOT_PAY_TOLL);
			}
		}
	}
	
	/**
	 * If current Player needs to pay another Player Sustainium credits but they do not have enough, 
	 * a Carbon points toll is payed instead. Current Player gains Carbon points and Owner's 
	 * Carbon points are decreased equivalently.
	 * 
	 * @param owner - Player who owns square landed on.
	 * @param resource - MAKES THIS METHOD MORE FLEXIBLE; CAN BE USED FOR CP OR SC
	 * @param amount - the amount of the specific resource to be used as a fee
	 * 
	 * NB: still needs edited to get the resource names just right, or might not even be
	 * best to pass Resource as a parameter, but can work out later.
	 * 
	 * NB NB: okay maybe this is not the best idea but it's more future proof so I'll
	 * look at it again later :)
	 */
	public void cannotPay(Player owner, Resource resource, int amount) {
		System.out.println(this.name + " doesn't have enough credits to pay!");
		System.out.println("Punishment is toll of " + amount + " " + resource.getClass().getSimpleName()); 
		this.increaseCarbonPoints(amount);
		owner.decreaseCarbonPoints(amount);
		System.out.println(this.name + "took on " + amount + " " + resource.getClass().getSimpleName() +
				" from " + owner.getName() + " for not paying up!");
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
	            
	         // If the square is developable, retrieve its development level and name
	            if (square instanceof DevelopableSquare developableSquare) {
	                developmentLevel = String.valueOf(developableSquare.getDevelopmentLevel());
	                developmentName = developableSquare.getDevelopmentName(); // Get development name
	            }
	            // Display the square's name, cost, development level, and development name
	            System.out.println("- " + ownableSquare.getName().getName() + " (Cost: " + ownableSquare.getCostToBuy() + 
	            		", Development Level: "+ developmentLevel + ", Development Name: " + developmentName + ")");
	            hasOwnedSquares = true;
	        }
	    }
	    // If the player owns no squares, display "None"
	    if (!hasOwnedSquares) {
	        System.out.println("None");
	    }
	}
	
}


