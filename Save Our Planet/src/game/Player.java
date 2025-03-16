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
	public static final int CANNOT_PAY_TOLL = 50; //can change this amount or any constants amounts
	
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
		this.position = 0; // defaulted to START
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
	 * @param cost - the cost to buy the square.
	 */
	@Override
	public void buyArea(OwnableSquare square, int cost) { //square will be passed in is specific e.g. Spaceship
		
			if (this.hasEnough(cost) && !square.isOwned()) { 
				//updating Sustainium credits
				this.spendSustainiumCredits(cost);	
				//set Owner
				square.setOwner(this);
				System.out.println(this.name + " bought " + square.getName);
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
	 * @param owner - Player who owns the square landed on
	 */
	@Override
	public void payTax(Player owner, int amount) { //PLAYER PASSED MUST BE this.getOwner in specific squares classes
		
		if (this.hasEnough(amount)) {
			this.spendSustainiumCredits(amount);
			owner.earnSustainiumCredits(amount); 
			System.out.println(this.name + " paid " + amount + "Sustainium credits to " + owner.getName());
		} else { 
			cannotPay(owner);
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
	 * @param cost - the cost to invest.
	 * @param owner - owner of square.
	 */
	@Override 
	public void investInDevelopment(DevelopableSquare square, int cost) {//NEED TO PASS IN OWNER
																
		if (this.hasEnough(cost)) {
			this.spendSustainiumCredits(cost);
			this.decreaseCarbonPoints(cost*(int)INVESTMENT_CARBON_POINTS_MULTIPLIER);
			owner.earnSustainiumCredits(OWNER_CREDITS_WHEN_INVESTED_IN); 
			System.out.println(name + " invested " + cost +" Sustainium credits in " + square.name);
			System.out.println(name + "'s receives a Carbon point reduction of: " + cost*(int)INVESTMENT_CARBON_POINTS_MULTIPLIER);
			System.out.println("Owner of square, " + owner + ", given " + OWNER_CREDITS_WHEN_INVESTED_IN
					+ "Sustainium credits.");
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
	 * @param areaOwner the Player targeted for the steal.
	 * @param tax the tax to be paid on a failed steal.
	 */

	@Override 
	public void attemptSteal(Player areaOwner) { //THIS METHOD NEEDS NORMAL TAX AMOUNT PASSED IN
		
		//Roll the dice and calculate the total rolled
		int[] diceRolls = Dice.rollDice();
		int roll = diceRolls[0] + diceRolls[1];
		    
		//checking if steal successful
		if (roll >= MIN_ROLL_TO_STEAL) {
			
			System.out.println("You rolled " + roll + ". Steal successful.");
			
			if (areaOwner.hasEnough(STEAL_CREDITS)) {//if owner enough credits to steal
				this.earnSustainiumCredits(STEAL_CREDITS);
				areaOwner.spendSustainiumCredits(STEAL_CREDITS);
				System.out.println(this.name + " successfully stole " + STEAL_CREDITS 
						+ " Sustainium credits from " + areaOwner.getName());
			} else { //owner not enough credits to steal
				System.out.println("Sorry " + areaOwner.getName() +" doesn't have that many Sustainium credits.");
				System.out.println(this.name + " steals "+ areaOwner.getName() + "'s total balance of " 
				+ areaOwner.getCredits() + " Sustainium credits.");
			}
			
		} else { //steal unsuccessful
		
			System.out.println("You rolled " + roll + ". Steal unsuccessful.");
			System.out.println(this.name + " must pay " + areaOwner.getName() + " a penalty of " + STEAL_PENALTY
					+ " Sustanium credits, as well as the normal tax of " + tax + " Sustainium credits.");
			
			if (this.hasEnough(STEAL_PENALTY+tax)) {
				this.spendSustainiumCredits(STEAL_PENALTY+tax);
				areaOwner.earnSustainiumCredits(STEAL_PENALTY+tax);
				System.out.println("Payment of penalty complete.");
			} else {
			this.cannotPay(areaOwner);
			}
		}
	}
	
	/**
	 * If current Player needs to pay another Player Sustainium credits but they do not have enough, 
	 * a Carbon points toll is payed instead. Current Player gains Carbon points and Owner's 
	 * Carbon points are decreased equivalently.
	 * 
	 * @param owner - Player who owns square landed on.
	 */
	public void cannotPay(Player owner) {
		
		System.out.println(this.name + " doesn't have enough credits to pay!");
		System.out.println("Punishment is toll of " + CANNOT_PAY_TOLL + " Carbon points."); 
		this.increaseCarbonPoints(CANNOT_PAY_TOLL);
		owner.decreaseCarbonPoints(CANNOT_PAY_TOLL);
		System.out.println(this.name + "gained " + CANNOT_PAY_TOLL + " Carbon points :(");
		System.out.println(owner.getName() + "lost " + CANNOT_PAY_TOLL + " Carbon points :)");
	}
	
}


