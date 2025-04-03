/**
 * 
 */
package game;

import java.util.List;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public abstract class DevelopableSquare extends OwnableSquare {

	// constants

	public static final TypewriterEffect typewriter = GameEngine.typewriter;

	public static final int DEFAULT_TEXT_DELAY_SPEED = GameEngine.DEFAULT_TEXT_DELAY_SPEED;

	/**
	 * All areas start at a base development level of 0.
	 */
	protected static final int BASE_DEVELOPMENT_LEVEL = 0;

	/**
	 * The maximum specified development level that all areas can reach is 4.
	 */
	protected static final int MAXIMUM_DEVELOPMENT_LEVEL = 4;

	/**
	 * The base cost to buy for all squares is 60, which is then passed through
	 * other multipliers to dynamically determine the final cost.
	 */
	protected static final int BASE_COST_TO_BUY = 40;

	/**
	 * Multiplier which dictates the small percentage of Carbon Points that a Player
	 * stands to lose by paying extra Sustainium Credits to invest in another
	 * Player's area.
	 */
	protected static final double INVESTMENT_CP_DISCOUNT_MULTIPLIER = 0.03; // 3% CP reduction

	/**
	 * Multiplier to calculate the number of Sustainium credits that a Player must
	 * pay to invest in another Player's developed area, as well as how many credits
	 * the Owner of that area then receives.
	 */
	protected static final double INVESTMENT_COST_MULTIPLIER = 0.5;

	/**
	 * Multiplier to calculate the number of Carbon Points deducted whenever a
	 * Player develops an area.
	 */
	protected static final double DEVELOPMENT_CARBON_POINT_DEDUCTION_MULTIPLIER = 0.05; // 5% CP reduction

	/**
	 * Default name returned when the development name of an area is queried.
	 */
	protected static final String UNDEVELOPED_SQUARE_NAME = "Undeveloped";

	/**
	 * Common multipliers for development costs, with array position respective to
	 * the current development level.
	 */
	protected static final double[] DEVELOPMENT_COST_MULTIPLIERS = { 1.5, 2.0, 2.5, 4.0 };

	// instance variables
	private int developmentLevel;
	protected List<String> developmentNames;
	protected FieldType field;

	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public DevelopableSquare(SquareName name, int costToBuy) {
		super(name, costToBuy);
		this.developmentLevel = BASE_DEVELOPMENT_LEVEL; // Start at level 0 (undeveloped).
		this.developmentNames = name.getDevelopmentNames(); // Initialize developmentNames
	}

	public String getDevelopmentName() {
		List<String> devNames = getName().getDevelopmentNames();
		if (devNames == null || devNames.isEmpty()) {
			return ""; // no development name; nothing returned
		}

		if (developmentLevel < BASE_DEVELOPMENT_LEVEL || developmentLevel > devNames.size()) {
			return "Unknown Development Level";
		}

		return developmentLevel == BASE_DEVELOPMENT_LEVEL ? UNDEVELOPED_SQUARE_NAME
				: this.getName().getDevelopmentNames().get(developmentLevel - 1);
	}

	/**
	 * THE COST TO DEVELOP A SQUARE FROM ONE LEVEL TO THE NEXT.
	 * 
	 * @return
	 */
	public int getDevelopmentCost() {
		if (developmentLevel >= MAXIMUM_DEVELOPMENT_LEVEL)
			return -1; // No further development
		return (int) (this.getCostToBuy() * DEVELOPMENT_COST_MULTIPLIERS[developmentLevel]);
	}

	public void setDevelopmentNames(String... names) {
		this.developmentNames = List.of(names);
	}

	public void printDevelopmentInfo() {
		System.out.println("Development Levels for " + getName() + ":");
		for (int i = 0; i < developmentNames.size(); i++) {
			typewriter.printWithDelay("Level " + (i + 1) + ": " + developmentNames.get(i), DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	/**
	 * 
	 * @param player
	 */
	public void develop(Player player, Board board) {
		StringBuilder sb = new StringBuilder();
		
		// Player cannot develop if they do not own all areas in a field
		if (!board.playerOwnsEntireField(player, this.getFieldType())) {
			typewriter.printWithDelay("Cannot be developed.", DEFAULT_TEXT_DELAY_SPEED);
			return;
		}

		// Validate that the player owns all areas in this field to develop
		if (board.playerOwnsEntireField(player, this.getFieldType())) {

			// Cannot develop if already at the maximum development level
			if (developmentLevel >= MAXIMUM_DEVELOPMENT_LEVEL) {
				typewriter.printWithDelay("This area is already fully developed", DEFAULT_TEXT_DELAY_SPEED);
				return;
			}

			// Player cannot develop with insufficient credits
			if (player.getCredits() < this.getDevelopmentCost()) {
				System.out.println("You do not have enough credits to develop this area.");
				return;
			}
			
			// If level is less than the max development level, it can still be developed
			if (developmentLevel < MAXIMUM_DEVELOPMENT_LEVEL) {
				if (player.getCredits() >= this.getDevelopmentCost()) {
					String prevName = getDevelopmentName();

					// Deduct credits and increase development level
					player.spendSustainiumCredits(this.getDevelopmentCost());
					
					sb.append(player.getDisplayName() + " paid " +
							this.getDevelopmentCost() + " Sustainium Credits to develop "
							+ this.getName().getFormattedName() + " from Level " + (developmentLevel) + " ("
							+ prevName);
					
					// DEVELOPMENT HAPPENS HERE
					this.developmentLevel++;
					
					int carbonDepletion = this.getFieldType().getCarbonDepletionPerLevel();
					player.decreaseCarbonPoints(carbonDepletion);
					
					String newName = getDevelopmentName(); // Get next level name

					sb.append(") to Level " + developmentLevel + " (" + newName + ").");
					typewriter.printWithDelay(sb.toString(), DEFAULT_TEXT_DELAY_SPEED);
					typewriter.printWithDelay(
							player.getDisplayName() + " also lost " + carbonDepletion
									+ " Carbon Points for establishing this new development!",
							DEFAULT_TEXT_DELAY_SPEED);
				}
			}
		}
	}

	/**
	 * @return the developmentLevel
	 */
	public int getDevelopmentLevel() {
		return developmentLevel;
	}

	/**
	 * @param developmentLevel the developmentLevel to set
	 */
	public void setDevelopmentLevel(int developmentLevel) {
		this.developmentLevel = developmentLevel;
	}

	/**
	 * Calculates the development level cost of an area; in other words, the 'value'
	 * of that area in Sustainium Credits now that it has been developed a
	 * respective number of times.
	 * 
	 * CUMULATIVE COST OF AN AREA FOLLOWING DEVELOPMENTS.
	 * 
	 * @return
	 */
	public int getTotalDevelopmentValue() {
		int totalValue = this.getCostToBuy(); // Start with base cost
		for (int i = 0; i < developmentLevel - BASE_DEVELOPMENT_LEVEL; i++) {
			totalValue += (int) (this.getCostToBuy() * DEVELOPMENT_COST_MULTIPLIERS[i]);
		}
		return totalValue;
	}

	/**
	 * CURRENT COST OF AN AREA BASED ON ITS DEVELOPMENT LEVEL.
	 */
	public int getCurrentDevelopmentLevelCost() {
		if (this.developmentLevel == BASE_DEVELOPMENT_LEVEL) {
			return BASE_COST_TO_BUY;
		} else {
			return (int) (this.getCostToBuy() * DEVELOPMENT_COST_MULTIPLIERS[developmentLevel - 1]
					+ BASE_COST_TO_BUY);
		}
	}

	/**
	 * Calculates the cost to invest in another Player's developed area, which in
	 * turn is how many credits this Player receives as a benefit.
	 * 
	 * @return
	 */
	public int getInvestmentCost() {
		return (int) (this.getCostToBuy() * INVESTMENT_COST_MULTIPLIER);
	}

	/**
	 * Calculates how many Carbon Points are deducted from a Player's balance
	 * whenever they invest in another Player's owned area.
	 * 
	 * @return - Carbon Points relative to the current development level at time of
	 *         investment * the set multiplier.
	 */
	public int getInvestmentCarbonPointDeduction() {
		return (int) (this.getTotalDevelopmentValue() * INVESTMENT_CP_DISCOUNT_MULTIPLIER);
	}

	public int getDevelopmentCarbonPointDeduction() {
		return (int) (this.getTotalDevelopmentValue() * DEVELOPMENT_CARBON_POINT_DEDUCTION_MULTIPLIER);
	}

	/**
	 * 
	 */
	@Override
	public int getLandingCost() {
		return (int) (this.getTotalDevelopmentValue() * LANDING_COST_MULTIPLIER);
	}

	/**
	 * 
	 */
	@Override
	public void onLanding(Player player, Board board) {
		String landingMessage = this.getName().getOnLandingMessageForLevel(this.getDevelopmentLevel());
		typewriter.printWithDelay(landingMessage, DEFAULT_TEXT_DELAY_SPEED);

		// If square is not owned
		if (!isOwned()) {
			typewriter.printWithDelay("This area is unowned and can be bought for " + this.getCostToBuy() + " Credits.",
					DEFAULT_TEXT_DELAY_SPEED);
			return;
		}

		// If square is owned by another player, tax is automatically paid
		if (!isOwnedBy(player)) {
			typewriter.printWithDelay("This square is owned by " + getOwner().getDisplayName(),
					DEFAULT_TEXT_DELAY_SPEED);

			// if not undeveloped, the development level is printed
			if (this.getDevelopmentLevel() != BASE_DEVELOPMENT_LEVEL) {
				typewriter.printWithDelay("Development level: " + this.getDevelopmentLevel(), DEFAULT_TEXT_DELAY_SPEED);
			}

			// tax is ALWAYS paid first
			player.payTax(this, this.getLandingCost());

		} else { // the Player owns this square themselves
			typewriter.printWithDelay("You own this square, " + player.getDisplayName() + ".",
					DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	public abstract FieldType getFieldType(); // Each subclass defines its type

	/**
	 * 
	 * @return
	 */
	public List<String> getDevelopmentNames() {
		return this.developmentNames;
	}
}
