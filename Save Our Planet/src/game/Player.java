package game;

/**
 * Represents a Player of the game.
 * @author shann
 */
public class Player implements Actions {

	//instance variables
	private String name;
	private CarbonPoints carbonPoints;
	private SustainiumCredits credits;
	private int position;

	/**
	 * Constructor to create a player
	 * @param name
	 */
<<<<<<< HEAD
	public Player(String name, CarbonPoints carbonPoints, SustainiumCredits credits,
			int position) {
		this.name = name;
		this.credits = new SustainiumCredits();
		this.carbonPoints = new CarbonPoints();
		this.position = 0; // defaulted to START
	}

	//getters
	public String getName() {
		return name;
	}
//think these need setters for when a method changes their value - for owners?
	
	
	public int getCredits() {
		return credits.getBalance();
	}

	public int getCarbonPoints() {
		return carbonPoints.getBalance();
	}
	
    // Spending and earning credits
    public void spendSustainiumCredits(int amount) {
        credits.deduct(amount);
    }

    public void earnSustainiumCredits(int amount) {
        credits.add(amount);
    }

    // Spending and earning Carbon Points
    public void increaseCarbonPoints(int amount) {
        carbonPoints.add(amount); // Increases CP (bad for the player!)
    }

    public void decreaseCarbonPoints(int amount) {
        carbonPoints.deduct(amount); // Decreases CP (good for the player!)
    }

	/**
	 * 
	 */
	@Override
	public void rollDice() { 
		int sum = Dice.rollDice();
		System.out.println("You rolled " +sum);
	}
	
	// MOVES TO GAMEBOARD
	@Override
	public void move() {
		int steps = Dice.rollDice();
		System.out.println("You rolled " +steps);
		position = (position + steps) % GameBoard.TOTAL_SQUARES;
    	System.out.println(name + " moved to position " + position);
		GameBoard.getSquare(position).onLanding(this);
	}
	
	//when selecting actions from .onLanding method - i think switch needs to be Player.payTax() etc
	//as cannot Actions doesn't actually implement the methods
	//think it needs a loop to if user picks invalid
	
	//i think the squares that implement onLanding need to invoke the buySquare method depending on users choice
	
	//public void buyArea(Square square, int amount) - josh's actions
	@Override
	public void buySquare(OwnableSquare square) { // chats
		if (square instanceof DevelopableSquare) { //can't instantiate Developable square as it is abstract
			DevelopableSquare ds = (DevelopableSquare) square;
			if (credits >= ds.costToBuy && !ds.isOwned()) { //getCostToBuy
				credits -= ds.costToBuy;								//need to check credits update method of ellies
				ds.setOwner(this);
				System.out.println(name + " bought " + ds.name);
			} else {//else - credits not enough
				System.out.println("Sorry, not enough credits, cannot buy.");
			}
			
		}
	} //
	
	//a lot of repeat code between all the specific developable squares
	//could we implement onLanding in the developable square class or are these methods different
	//if just numbers different then make constants that developable square could access for each type
	//we can make a fully implemented method in an abstratc class that can be called by subclasses right??

	@Override
	public void payTax(Player owner, int amount) { //need these passed in from specific square methods
		if (credits >= amount) {
			credits -= amount;
			owner.credits += amount;
			System.out.println(name + " paid " + amount + " to " + owner.getName());
		} else {
			System.out.println(name + " doesn't have enough credits to pay rent!");
		}
	}

	@Override
	public void investInDevelopment(DevelopableSquare square) {//this should be grand as specific squares
																//are coming from this class
		//josh's has  (Square square, int amount)
		//chats code
		int investmentCost = square.costToBuy / 2;
		if (credits >= investmentCost) {
			credits -= investmentCost;
			carbonPoints -= (int) (investmentCost * 0.03);//make 0.03 a constant
			System.out.println(name + " invested in " + square.name);
		}
	}

	@Override
	public void attemptSteal(Player owner) { //boolean return true or false - joshs
		//how to get owner?? - method called in each square types switch
		int roll = Dice.rollDice();
		if (roll >= 8) {
			int stolenCredits = 100; //make constant
			credits += stolenCredits;
			owner.credits -= stolenCredits; //think it needs to be owner.setCredits(owner.getCredits - stolenCredits)
			System.out.println(name + " successfully stole " + stolenCredits + " credits from " + owner.getName());
		} else {
			int penalty = 50;
			credits -= penalty;
			owner.credits += penalty; //owner.setCredits(owner.getCredits - penalty)
			System.out.println(name + " failed to steal and paid " + penalty + " credits as a fine to " +owner.getName());
		}
	}
	
	//need develop square method -  add validate with isDevelopable (from developable)
	//option to be called at start of each players turn
	//check player owns all instances of square type
	//check player has enough credits
	//player credits updated
	//space development level updated
=======
	public Player(String name) {
		this.name = name;
		this.credits = new SustainiumCredits();
		this.carbonPoints = new CarbonPoints();
		this.position = 0; // defaulted to START
	}

	/**
	 * @return the position
	 */
	public int getPosition() {
		return position;
	}

	/**
	 * @param position the position to set
	 */
	public void setPosition(int position) {
		this.position = position;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	//getters
	public String getName() {
		return name;
	}
//think these need setters for when a method changes their value - for owners?
	
	
	public int getCredits() {
		return credits.getBalance();
	}

	public int getCarbonPoints() {
		return carbonPoints.getBalance();
	}
	
    // Spending and earning credits
    public void spendSustainiumCredits(int amount) {
        credits.deduct(amount);
    }

    public void earnSustainiumCredits(int amount) {
        credits.add(amount);
    }

    // Spending and earning Carbon Points
    public void increaseCarbonPoints(int amount) {
        carbonPoints.add(amount); // Increases CP (bad for the player!)
    }

    public void decreaseCarbonPoints(int amount) {
        carbonPoints.deduct(amount); // Decreases CP (good for the player!)
    }

	/**
	 * 
	 */
	public void takeTurn(Board board, Dice dice) {
	    int[] rollResult = dice.rollDice(); // Roll the dice
	    int totalRoll = rollResult[0] + rollResult[1];

	    System.out.println(name + " rolled a " + rollResult[0] + " and a " + rollResult[1] + ", that's " + totalRoll + ".");

	    board.movePlayer(this, totalRoll); // Move player on the board
	}
	
	// MOVES TO GAMEBOARD
//	@Override
//	public void move() {
//		int steps = Dice.rollDice();
//		System.out.println("You rolled " +steps);
//		position = (position + steps) % GameBoard.TOTAL_SQUARES;
//    	System.out.println(name + " moved to position " + position);
//		GameBoard.getSquare(position).onLanding(this);
//	}
	
	//when selecting actions from .onLanding method - i think switch needs to be Player.payTax() etc
	//as cannot Actions doesn't actually implement the methods
	//think it needs a loop to if user picks invalid
	
	//i think the squares that implement onLanding need to invoke the buySquare method depending on users choice
	
	//public void buyArea(Square square, int amount) - josh's actions
	@Override
	public void buySquare(OwnableSquare square) { // chats
		if (square instanceof DevelopableSquare) { //can't instantiate Developable square as it is abstract
			DevelopableSquare ds = (DevelopableSquare) square;
			if (credits >= ds.costToBuy && !ds.isOwned()) { //getCostToBuy
				credits -= ds.costToBuy;								//need to check credits update method of ellies
				ds.setOwner(this);
				System.out.println(name + " bought " + ds.name);
			} else {//else - credits not enough
				System.out.println("Sorry, not enough credits, cannot buy.");
			}
			
		}
	} //
	
	//a lot of repeat code between all the specific developable squares
	//could we implement onLanding in the developable square class or are these methods different
	//if just numbers different then make constants that developable square could access for each type
	//we can make a fully implemented method in an abstratc class that can be called by subclasses right??

	@Override
	public void payTax(Player owner, int amount) { //need these passed in from specific square methods
		if (credits >= amount) {
			credits -= amount;
			owner.credits += amount;
			System.out.println(name + " paid " + amount + " to " + owner.getName());
		} else {
			System.out.println(name + " doesn't have enough credits to pay rent!");
		}
	}

	@Override
	public void investInDevelopment(DevelopableSquare square) {//this should be grand as specific squares
																//are coming from this class
		//josh's has  (Square square, int amount)
		//chats code
		int investmentCost = square.costToBuy / 2;
		if (credits >= investmentCost) {
			credits -= investmentCost;
			carbonPoints -= (int) (investmentCost * 0.03);//make 0.03 a constant
			System.out.println(name + " invested in " + square.name);
		}
	}

	@Override
	public void attemptSteal(Player owner) { //boolean return true or false - joshs
		//how to get owner?? - method called in each square types switch
		int roll = Dice.rollDice();
		if (roll >= 8) {
			int stolenCredits = 100; //make constant
			credits += stolenCredits;
			owner.credits -= stolenCredits; //think it needs to be owner.setCredits(owner.getCredits - stolenCredits)
			System.out.println(name + " successfully stole " + stolenCredits + " credits from " + owner.getName());
		} else {
			int penalty = 50;
			credits -= penalty;
			owner.credits += penalty; //owner.setCredits(owner.getCredits - penalty)
			System.out.println(name + " failed to steal and paid " + penalty + " credits as a fine to " +owner.getName());
		}
	}

>>>>>>> refs/heads/field-areas
	
}


