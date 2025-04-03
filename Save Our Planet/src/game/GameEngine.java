/**
 * 
 */
package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 * @author josh runs game
 */
public class GameEngine {

	/**
	 * Typewriter effect to print selected text in the game with a delay such that
	 * it is easy to follow.
	 */
	public static final TypewriterEffect typewriter = new TypewriterEffect();

	public static final int DEFAULT_TEXT_DELAY_SPEED = 10; // 10

	/**
	 * 
	 */
	public static HashSet<String> usedNames = new HashSet<>();

	public static final int TURN_LIMIT_PER_PLAYER = 30;

	public static final int MINIMUM_PLAYERS_NUMBER = 2;

	public static final int MAXIMUM_PLAYERS_NUMBER = 4;

	public static final AsciiDisplay ascii = new AsciiDisplay();

	public static ArrayList<Player> players = new ArrayList<Player>();
	public static Dice dice = new Dice();
	public static Board board = new Board();
	public static Scanner sc = new Scanner(System.in);

	/**
	 * @param args game run here
	 */
	public static void main(String[] args) {

		typewriter.printWithDelay(ascii.getWelcomeArt(), 1);
		
		displayGameRules();
		
		printAllPrices();
		
		typewriter.printWithDelay("It is recommended you put your console into fullscreen mode and to use dark mode!", DEFAULT_TEXT_DELAY_SPEED);

		setNumberOfPlayersAndNames();
		
		establishTurnOrder();
		
		takePrintingBreak(1000);

		playTheGame();
		
		quitGame(null);
	}

	/**
	 * 
	 */
	public static void setNumberOfPlayersAndNames() {
		int playerInput;
		boolean validInput = false;

		typewriter.printWithDelay("Please enter number of players between 2 and 4:", DEFAULT_TEXT_DELAY_SPEED);

		do {
			try {
				playerInput = Integer.parseInt(sc.nextLine());
				if (playerInput < MINIMUM_PLAYERS_NUMBER || playerInput > MAXIMUM_PLAYERS_NUMBER) {

					typewriter.printWithDelay("Please enter a number between 2 and 4.", DEFAULT_TEXT_DELAY_SPEED);
					validInput = false;
				} else {
					for (int i = 0; i < playerInput; i++) {
						String playerName = validatePlayerName(i + 1);
						Player player = new Player(playerName);
						player.choosePlayerFontColour();
						player.choosePlayerIcon();
						players.add(player);
						typewriter.printWithDelay("Welcome, " + player.getDisplayName() + "!",
								DEFAULT_TEXT_DELAY_SPEED);
						System.out.println();
						validInput = true;
					}
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid number between 2 and 4.");
			}
		} while (!validInput);

//		typewriter.printWithDelay("Number of players: " + players.size(), DEFAULT_TEXT_DELAY_SPEED);
//		int playerTally = 1;
//		for (Player player : players) {
//			typewriter.printWithDelay("Player " + playerTally + " name: " + player.getDisplayName(),
//					DEFAULT_TEXT_DELAY_SPEED);
//			playerTally++;
//		}
	}

	/**
	 * 
	 */
	public static String validatePlayerName(int playerNumber) {
		String name;

		while (true) {
			typewriter.printWithDelay("Please enter player " + playerNumber + " name (no spaces recommended):",
					DEFAULT_TEXT_DELAY_SPEED);
			name = sc.nextLine().trim();

			if (usedNames.contains(name)) {
				typewriter.printWithDelay("Sorry, that name is already taken. Please choose another.",
						DEFAULT_TEXT_DELAY_SPEED);
			} else if (name.isEmpty()) {
				typewriter.printWithDelay("Name cannot be empty. Please enter a valid name.", DEFAULT_TEXT_DELAY_SPEED);
			} else {
				usedNames.add(name);
				break;
			}
		}
		return name;
	}

	/**
	 * 
	 */
	public static void establishTurnOrder() {

//		int playerTally = 1;
		Set<Integer> rolledValues = new HashSet<>();

		typewriter.printWithDelay("Rolling dice for all players to decide play order:", DEFAULT_TEXT_DELAY_SPEED);
		
		for (Player player : players) {
			int totalRoll;
			do {
				int[] diceRoll = dice.rollDice();
				totalRoll = diceRoll[0] + diceRoll[1];
			} while (rolledValues.contains(totalRoll)); // Keep rolling if value is already taken

			rolledValues.add(totalRoll); // Store unique roll
			player.setTurnOrderRoll(totalRoll); // this is what gets compared

			typewriter.printWithDelay(player.getDisplayName() + " rolled " + totalRoll, DEFAULT_TEXT_DELAY_SPEED);
			//playerTally++;

		}
		typewriter.printWithDelay("Turn order is now: ", DEFAULT_TEXT_DELAY_SPEED);
		Collections.sort(players, new CompareValuesForTurnOrder());
		for (Player player : players) {
			typewriter.printWithDelay(player.getDisplayName(), DEFAULT_TEXT_DELAY_SPEED);
		}
		System.out.println();
	}

	// Create a class to hold the flags for the turn
	/**
	 * 
	 */
	class TurnFlags {
		boolean canInvestInDevelopment = true;
		boolean canAttemptSteal = true;
	}

	public static void playTheGame() {
		
		typewriter.printWithDelay("Okay, let's go!", DEFAULT_TEXT_DELAY_SPEED);

		int turnCounter = 1;
		int totalTurns = players.size() * TURN_LIMIT_PER_PLAYER;

		do {

			for (Player player : players) {
				System.out.println(); // new line for spacing

				// map of board and updates is displayed at the start of each turn
				displayBoardMap(board, players);

				typewriter.printWithDelay("\nTurn "+ turnCounter + " out of "+ totalTurns , DEFAULT_TEXT_DELAY_SPEED);
				typewriter.printWithDelay("\nIt is " + player.getDisplayName() + "'s turn!", DEFAULT_TEXT_DELAY_SPEED);

				// takes a turn
				player.takeTurn(board, dice);

				boolean turnOver = false;

				while (!turnOver) {
					turnOver = showDynamicMenu(player, board.getSquare(player.getPosition()));
				}

				// shows the player's updated balance of resources after a turn
				player.displayPlayerResources();

				player.resetTurn(); // Call this at the start of the player's turn
				turnCounter++;

				// displays board and updates at the start of each turn
				// displayBoardMap(board, players);
			}
		} while (turnCounter <= totalTurns);

		// tells players if and when they run out of turns
		if (turnCounter >= totalTurns) {
			typewriter.printWithDelay("You're out of turns!", DEFAULT_TEXT_DELAY_SPEED);
		}
	}
	
	/**
	 * AI was used heavily here. A basic menu system was created first that had exception handling and 
	 * interpreted where a player had landed to give them a list of options based on this.
	 * AI was provided with the basic menu to make it more dynamic and ensure that players received options in 
	 * correct number order rather than 1, 2, 4, 7 for example
	 * @param player
	 * @param currentSquare
	 */
	public static boolean showDynamicMenu(Player player, Square currentSquare) {
		System.out.println(); // new line for spacing

		Map<Integer, Runnable> actionMap = new HashMap<>();
		Map<Integer, String> descriptions = new HashMap<>();
		int optionNumber = 1;

		// Dynamically add context-based actions:
		if (currentSquare instanceof OwnableSquare ownableSquare && !ownableSquare.isOwned()) {
			actionMap.put(optionNumber, () -> player.buyArea(ownableSquare, board));
			descriptions.put(optionNumber++, "Buy Area");
		}

		// Add "Develop Square" option if the player can make developments - ONCE PER TURN
		if (playerHasDevelopableSquares(player) && !player.hasDevelopedThisTurn()) {
			actionMap.put(optionNumber, () -> {
				
				boolean developed = developAnySquare(player); // whether player developed or not
				if (developed) {
					player.setHasDevelopedThisTurn(true); // disable only when done
					typewriter.printWithDelay("Development successful! This action is now locked for this turn.", DEFAULT_TEXT_DELAY_SPEED);
				} else {
					typewriter.printWithDelay("Development cancelled. You can still choose to develop this turn.", DEFAULT_TEXT_DELAY_SPEED);
				}
			});
			descriptions.put(optionNumber++, "Develop Square");
		}
		
		// Only show Invest in Development or Steal if both options are available

		if (!player.isHasInvestedOrStolenThisTurn()) { // Only show options if neither has been used
			if (currentSquare instanceof DevelopableSquare developableSquare && developableSquare.isOwned()
					&& !developableSquare.isOwnedBy(player) && developableSquare.getDevelopmentLevel() > 0) {
				actionMap.put(optionNumber, () -> {
					boolean successfulInvestment = player.investInDevelopment(developableSquare);
					if(successfulInvestment) {
						player.setHasInvestedOrStolenThisTurn(true); // Disable both actions
						typewriter.printWithDelay(
								"You have invested in a development! This action is now locked for this turn.",
								DEFAULT_TEXT_DELAY_SPEED);
					} else {
						typewriter.printWithDelay("The investment did not go ahead.", DEFAULT_TEXT_DELAY_SPEED);
					}
				});
				descriptions.put(optionNumber++, "Invest in Development" + " (" + developableSquare.getInvestmentCost() + " Credits)");
			}

			if (currentSquare instanceof OwnableSquare ownableSquare && ownableSquare.isOwned()
					&& !ownableSquare.isOwnedBy(player)) {
				actionMap.put(optionNumber, () -> {
					player.attemptSteal(ownableSquare.getOwner(), ownableSquare, dice);
					player.setHasInvestedOrStolenThisTurn(true); // Disable both actions
					typewriter.printWithDelay("You attempted a steal. This action is now locked for this turn.",
							DEFAULT_TEXT_DELAY_SPEED);
				});
				descriptions.put(optionNumber++, "Attempt Steal");
			}
		}
		
		// Adding the option to resell an owned square to another player
		if (playerHasOwnedSquares(player)) {
			actionMap.put(optionNumber, () -> {
				boolean successfulResell = resellAnySquare(player); // whether player developed or not
				if (successfulResell) { 
					typewriter.printWithDelay("The exchange was successful!", DEFAULT_TEXT_DELAY_SPEED);
				}
			});
			descriptions.put(optionNumber++, "Resell Owned Square");
		}

		// Add always-available actions:
		actionMap.put(optionNumber, GameEngine::openRulesMenu);
		descriptions.put(optionNumber++, "Open Rules");

		// Add "Display All Players' Info" option:
		actionMap.put(optionNumber, () -> displayAllPlayersInfo(board));
		descriptions.put(optionNumber++, "Display All Players' Info");

		// Add "End Turn" and "Quit Game" options:
		actionMap.put(optionNumber, () -> typewriter.printWithDelay(player.getDisplayName() + " ended their turn.",
				DEFAULT_TEXT_DELAY_SPEED));
		descriptions.put(optionNumber++, "End Turn");

		// Add "Quit Game" option with confirmation
		actionMap.put(optionNumber, () -> {
			String userChoice = promptYesNo("Are you sure you want to quit?");
			if (userChoice.equals("yes") || userChoice.equals("y")) {
				quitGame(player);
			} else {
				System.out.println("Quit cancelled. Returning to game.");
				// showDynamicMenu(player, currentSquare); // Re-show menu
			}
		});
		descriptions.put(optionNumber, "Quit Game");

		// Ensure the menu keeps running until a valid selection is made
		while (true) {
			// Print the full dynamic menu:
			descriptions.forEach((key, desc) -> System.out.println(key + ". " + desc));

			// Handle input:
			typewriter.printWithDelay("Enter your choice: ", DEFAULT_TEXT_DELAY_SPEED);
			try {
				int userChoice = Integer.parseInt(sc.nextLine());

				Runnable chosenAction = actionMap.get(userChoice);
				if (chosenAction != null) {
					chosenAction.run();

					// If they picked "End Turn," return true
					String selectedAction = descriptions.get(userChoice);
					if (selectedAction.equals("End Turn")) {
						return true; // End turn
					}
					return false; // Continue turn for other actions
				} else {
					typewriter.printWithDelay("Invalid selection. Please try again.", DEFAULT_TEXT_DELAY_SPEED);
				}
			} catch (NumberFormatException e) {
				typewriter.printWithDelay("Invalid input. Please enter a number.", DEFAULT_TEXT_DELAY_SPEED);
			}

		}
	}

	/**
	 * 
	 */
	public static void quitGame(Player quitter) {

		// Notifies everyone that someone has decided to quit
		if (quitter != null) {
			typewriter.printWithDelay(
					quitter.getDisplayName() + " has chosen to quit the game. Ending the game for all players...",
					DEFAULT_TEXT_DELAY_SPEED);
		}

		// If no players are left, end the game immediately
		if (players.isEmpty()) {
			System.out.println("All players have quit. No winner.");
			System.exit(0);
		}

		System.out.println("Game is over! Final scores and winner: ");

		// Sort the players by score
		Collections.sort(players, new CompareForDeterminingWinner());

		// Remove the quitter if present, then add them at the end
		if (quitter != null && players.contains(quitter)) {
			players.remove(quitter);
			players.add(quitter); // Put the quitter in last place
		}

		Player winner = players.get(0);

		// Print out all player's final scores (only 1 line each so max 4 lines - I
		// think it would be nice to see as a Player)
		System.out.println("Final scores:");
		System.out.println("---------------------------------------------------------");
		for (Player player : players) {
			System.out.println(player.getName() + " - Carbon Points: " + player.getCarbonPoints()
					+ ", Sustainium Credits: " + player.getCredits() + "\n");
		}

		// Print winner ASCII art
		typewriter.printWithDelay(ascii.getWinnerArt(winner), DEFAULT_TEXT_DELAY_SPEED);
		System.exit(0); // ends game completely
	}

	// need to implement file reader for reading in of rules
	/**
	 * 
	 */
	public static void openRulesMenu() {
		System.out.println(); // new line for spacing
		System.out.println("... Rules Menu ...");
		System.out.println("1. General Game Rules");
		System.out.println("2. Property & Development Rules");
		System.out.println("3. Reselling Rules");
		System.out.println("4. Stealing Rules");
		System.out.println("0. Go Back to Main Menu");
		System.out.println(); // new line for spacing

		int ruleChoice = Integer.parseInt(sc.nextLine());

		switch (ruleChoice) {
		case 1:
			typewriter.printWithDelay(GameRules.GENERAL_RULES, DEFAULT_TEXT_DELAY_SPEED);
			break;
		case 2:
			typewriter.printWithDelay(GameRules.PROPERTY_RULES, DEFAULT_TEXT_DELAY_SPEED);
			break;
		case 3:
			typewriter.printWithDelay(GameRules.RESELLING_RULES, DEFAULT_TEXT_DELAY_SPEED);
			break;
		case 4:
			typewriter.printWithDelay(GameRules.STEALING_RULES, DEFAULT_TEXT_DELAY_SPEED);
			break;
		case 0:
			break; // Go back to the main menu
		default:
			typewriter.printWithDelay("Invalid selection, please try again.", DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	/**
	 * needed for displaying the players info to the menu from the player info
	 * displayed start of each turn
	 * 
	 * @param board
	 */
	public static void displayAllPlayersInfo(Board board) {
		typewriter.printWithDelay("\n=== All Players' Information ===", DEFAULT_TEXT_DELAY_SPEED);
		for (Player player : players) {
			typewriter.printWithDelay("\n=== Player: " + player.getDisplayName() + " ===", DEFAULT_TEXT_DELAY_SPEED);
			player.displayPlayerInfo(board);
			// Separator between players
			typewriter.printWithDelay("---------------------------------------------------------------------------------------", DEFAULT_TEXT_DELAY_SPEED);
		}
	}


	/**
	 * AI was heavily used to help with cleaning up this method.
	 * @param board
	 * @param players
	 */
	public static void displayBoardMap(Board board, List<Player> players) {
		typewriter.printWithDelay("Displaying board...", DEFAULT_TEXT_DELAY_SPEED);
		takePrintingBreak(500);

		StringBuilder line = new StringBuilder();
		line.append("----- Map of Board -----\n");

		for (int pos = 1; pos <= Board.TOTAL_SQUARES; pos++) {
			Square sq = board.getSquare(pos);

			// Start by building the output line with the square name:
			line.append(pos).append(". ").append(sq.getName().getName());

			// displaying emojis to indicate the field of each area
			if (sq instanceof DevelopableSquare devSq) {
					line.append(" " + devSq.getFieldType().getFieldEmoji() + " ");
				}

			// If it's an OwnableSquare, display ownership
			if (sq instanceof OwnableSquare ownable) {
				String ownerName = ownable.isOwned() ? ownable.getOwner().getDisplayName() : "UNOWNED";
				line.append(" | Owner: ").append(ownerName);
			}

			// If it's a DevelopableSquare, display dev level
			if (sq instanceof DevelopableSquare devSq) {
				if (devSq.getDevelopmentLevel() == DevelopableSquare.BASE_DEVELOPMENT_LEVEL) {
					line.append("");
				} else {
					line.append(" | Dev Level: ").append(devSq.getDevelopmentLevel());
				}
			}
			line.append("\n");
		}
		line.append("-------------------------\n");
		line.append(FieldType.PLANET.getFieldEmoji() + " = " + FieldType.PLANET.getName() + "\n");
		line.append(FieldType.SPACESHIP.getFieldEmoji() + " = " + FieldType.SPACESHIP.getName() + "\n");
		line.append(FieldType.SPACE_STATION.getFieldEmoji() + " = " + FieldType.SPACE_STATION.getName() + "\n");
		line.append(FieldType.VOLCANIC_MOON.getFieldEmoji() + " = " + FieldType.VOLCANIC_MOON.getName() + "\n");
		System.out.println(line.toString());
	}

	/**
	 * AI was heavily used to create this method.
	 * 
	 * @param message
	 * @param min
	 * @param max
	 * @param sc
	 * @return
	 */
	public static int promptForValidInt(String message, int min, int max, Scanner sc) {
		while (true) {
			typewriter.printWithDelay(message, DEFAULT_TEXT_DELAY_SPEED);
			try {
				int input = Integer.parseInt(sc.nextLine());
				if (input >= min && input <= max) {
					return input;
				} else {
					typewriter.printWithDelay("Please enter a number between " + min + " and " + max + ".",
							DEFAULT_TEXT_DELAY_SPEED);
				}
			} catch (NumberFormatException e) {
				typewriter.printWithDelay("Invalid input. Please enter a number.", DEFAULT_TEXT_DELAY_SPEED);
			}
		}
	}

	/**
	 * AI was heavily used to create this method.
	 * 
	 * @param message
	 * @return
	 */
	public static String promptYesNo(String message) {
		while (true) {
			typewriter.printWithDelay(message + " (yes/no): ", DEFAULT_TEXT_DELAY_SPEED);
			String input = sc.nextLine().trim().toLowerCase();
			if (input.equals("yes") || input.equals("y") || input.equals("no") || input.equals("n")) {
				return input;
			}
			typewriter.printWithDelay("Invalid input, please enter 'yes' or 'Y', 'no' or 'N'.", DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	/**
	 * Takes a break from printing of a specified time to allow Players to adjust to
	 * typewriter printing mixed in with block printing of maps etc.
	 * 
	 * @param delay
	 */
	private static void takePrintingBreak(int delay) {
		try {
			Thread.sleep(delay);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param seller
	 */
	public static boolean resellAnySquare(Player seller) {
	    System.out.println("\n=== Resell A Square ===");
	    
	    // 1. List owned squares:
	    List<OwnableSquare> ownedSquares = new ArrayList<>();
	    int index = 1;
	    for (Square square : board.getSquares()) {
	    	
	        if (square instanceof OwnableSquare ownableSquare && ownableSquare.isOwnedBy(seller)) {
	            System.out.println(index + ". " + ownableSquare.getName().getName());
	            ownedSquares.add(ownableSquare);
	            index++;
	        }
	    }

	    if (ownedSquares.isEmpty()) {
	        System.out.println("You don't own any squares to sell.");
	        return false;
	    }
	    System.out.println("0. Cancel");

	    // 2. Let the seller choose which square to sell:
	    int squareChoice = promptForValidInt("Enter the number of the square to sell, or 0 to cancel:", 0, ownedSquares.size(), sc);
	    if (squareChoice == 0) {
	        System.out.println("Cancelled resale.");
	        return false;
	    }
	    OwnableSquare chosenSquare = ownedSquares.get(squareChoice - 1);

	    int squareValue = (chosenSquare instanceof DevelopableSquare devSquare)
	            ? devSquare.getTotalDevelopmentValue()
	            : chosenSquare.getCostToBuy();

	    // 3. List potential buyers (exclude seller and filter by credit):
	    List<Player> potentialBuyers = new ArrayList<>();
	    int buyerIndex = 1;
	    System.out.println("\nPotential Buyers:");
	    for (Player player : players) {
	        if (!player.equals(seller) && player.getCredits() >= squareValue) {
	            System.out.println(buyerIndex + ". " + player.getDisplayName() + " (Credits: " + player.getCredits() + ")");
	            potentialBuyers.add(player);
	            buyerIndex++;
	        }
	    }
	    if (potentialBuyers.isEmpty()) {
	        System.out.println("No players have enough Credits to buy this square.");
	        return false;
	    }
	    System.out.println("0. Cancel");

	    // 4. Seller chooses buyer:
	    int buyerChoice = promptForValidInt("Enter the number of the buyer or 0 to cancel:", 0, potentialBuyers.size(), sc);
	    if (buyerChoice == 0) {
	        System.out.println("Cancelled resale.");
	        return false;
	    }
	    Player buyer = potentialBuyers.get(buyerChoice - 1);

	    // 5. Display trade details:
	    System.out.println("\n=== Trade Proposal ===");
	    System.out.println("Seller: " + seller.getDisplayName());
	    System.out.println("Buyer: " + buyer.getDisplayName());
	    System.out.println("Square: " + chosenSquare.getName().getName());
	    System.out.println("Cost: " + squareValue + " Sustainium Credits");

	    // 6. Confirmations:
	    String buyerDecision = promptYesNo(buyer.getDisplayName() + ", do you accept this trade?");
	    if (!buyerDecision.equals("yes") && !buyerDecision.equals("y")) {
	        System.out.println("Trade declined by " + buyer.getDisplayName());
	        return false;
	    }

	    String sellerDecision = promptYesNo(seller.getDisplayName() + ", do you confirm the trade?");
	    if (!sellerDecision.equals("yes") && !sellerDecision.equals("y")) {
	        System.out.println("Trade cancelled by " + seller.getDisplayName());
	        return false;
	    }

	    // 7. Execute trade:
	    buyer.spendSustainiumCredits(squareValue);
	    seller.earnSustainiumCredits(squareValue);
	    chosenSquare.setOwner(buyer);

	    typewriter.printWithDelay(chosenSquare.getName().getName() + " is now owned by " + buyer.getDisplayName(), DEFAULT_TEXT_DELAY_SPEED);
	    System.out.println(squareValue + " Credits transferred from " + buyer.getDisplayName() + " to " + seller.getDisplayName());
	    System.out.println("Exchange complete!");

		//Print players resource balance
		System.out.println();
		seller.displayPlayerResources();
		buyer.displayPlayerResources();
		System.out.println();

	    return true;
	}

	/**
	 * 
	 * @param player
	 * @return
	 */
	public static boolean playerHasOwnedSquares(Player player) {
		for (Square square : board.getSquares()) {
			if (square instanceof OwnableSquare ownableSquare && ownableSquare.isOwnedBy(player)) {
				return true; // Player owns at least one square
			}
		}
		return false; // Player owns no squares
	}

	/**
	 * 
	 * @param player
	 * @return
	 */
	public static boolean playerHasDevelopableSquares(Player player) {
		for (Square square : board.getSquares()) {
			if (square instanceof DevelopableSquare developableSquare && developableSquare.isOwnedBy(player)
					&& board.playerOwnsEntireField(player, developableSquare.getFieldType())
					&& developableSquare.getDevelopmentLevel() < DevelopableSquare.MAXIMUM_DEVELOPMENT_LEVEL) {
				return true; // Player can develop at least one square
			}
		}
		return false; // Player cannot develop any squares
	}

	/**
	 * 
	 * @param player
	 */
	public static boolean developAnySquare(Player player) {
		System.out.println("\n=== Develop Any Square ===");
		System.out.println("Select a square to develop:");
		System.out.println("0. Cancel");


		// Display all developable squares owned by the player
		List<DevelopableSquare> developableSquares = new ArrayList<>();
		int index = 1;
		for (Square square : board.getSquares()) {
			if (square instanceof DevelopableSquare developableSquare && developableSquare.isOwnedBy(player)
					&& board.playerOwnsEntireField(player, developableSquare.getFieldType())
					&& developableSquare.getDevelopmentLevel() < DevelopableSquare.MAXIMUM_DEVELOPMENT_LEVEL
					&& board.canDevelopSquareEvenly(developableSquare)) {
				// then add to the displayed list if all conditions fulfilled
				System.out.println(index + ". " + developableSquare.getName().getName() + " (Current Development Level: "
						+ developableSquare.getDevelopmentLevel() + ") | Cost to Develop: " + developableSquare.getDevelopmentCost());
				developableSquares.add(developableSquare);
				index++;
			}
		}

		if (developableSquares.isEmpty()) {
			System.out.println("You do not own any squares that can be developed.");
			return false; // no development
		}

		// Get the player's choice
		int choice = promptForValidInt("Enter the number of the square to develop, or 0 to cancel:", 0, developableSquares.size(), sc);
		
		// allows player to return to the previous menu
		if (choice == 0) {
		    return false; // no development
		};
		
		DevelopableSquare selectedSquare = developableSquares.get(choice - 1);
	
		// Can ONLY develop if player has sufficient credits
		if(player.getCredits() >= selectedSquare.getDevelopmentCost()) {
			// Develop the selected square
			selectedSquare.develop(player, board);
			return true; // development took place for this turn
		} else {
			typewriter.printWithDelay("You do not have enough credits!", DEFAULT_TEXT_DELAY_SPEED);
			return false;
		}
	}

	private static void displayGameRules() {
	    String rules = """
	        \n
	        Save Our Planet – Rules
	        
	        1. Setup
	        \t2 to 4 players. Roll a die to decide play order, where the highest number goes first. \n\tEach player starts with 200 Sustainium Credits (SC) and 800 Carbon Points (CP).
	        
	        2. Turns
	        \tRoll two 3-sided dice. View rules or game board (optional). \n\tFollow square effects: Unowned: Buy or skip | Owned: Pay 50% of the area's total value | Special: Unique effects.
	        
	        3. Buying & Developing
	        \tBuy all areas in one of the four fields to begin developing. \n\tDevelopments have an immediate one-time reduction of CP and a scaled reduction upon passing HQ, based on number of developments.
	        
	        4. Resources & Trading
	        \tPass HQ to Gain 50 SC. Players can resell areas that they own. \n\tWhen landing on a developed square, players can 'invest' (pay extra SC) for both investor and owner to benefit from a small CP reduction.
	        
	        5. Stealing Resources
	        \tWhen landing on an owned area, players can attempt a steal. Roll a 5 or higher for success.\n\tSuccess provides a boost to SC and a loss of CP, but failure results in a penalty.
	        
	        6. Winning
	        \tFirst player to reach 0 Carbon Points is the winner.
	        \tIf the turn limit is reached, the lowest Carbon Points wins. In the event of a tie, the most Sustainium Credits wins instead.
	        \tIf a player chooses to quit, they are exempt from winning and the whole game ends.
	        """;
	    
	    typewriter.printWithDelay(rules, DEFAULT_TEXT_DELAY_SPEED);
	    
	}
	    // Helper method to print each field's prices
	    private static void printAllPrices() {
	    	System.out.printf("-------------------------------------------%n");
	  	    System.out.printf("            Area Prices         %n");
	  	    System.out.printf("    Purchasing and Developing    %n");
	  	    System.out.printf("-------------------------------------------%n");
	  	    System.out.printf("| %-10s | %4s | %5s | %5s | %5s | %5s |%n", 
	  	        "FIELD", "BUY", "DEV-1", "DEV-2", "DEV-3", "DEV-4");
	  	    System.out.printf("-------------------------------------------%n");

	  	    // Print prices for each field type
	  	    printFieldPrices("Spaceship    ", 30, 45, 60, 75, 120);       // Cheap field (1.5x, 2.0x, 2.5x, 4.0x)
	  	    printFieldPrices("Planet       ", 40, 60, 80, 100, 160);   // Moderate field
	  	    printFieldPrices("Space Station", 40, 60, 80, 100, 160); // Moderate field
	  	    printFieldPrices("Volcanic Moon", 60, 90, 120, 150, 240); // Expensive field

	  	    System.out.printf("-------------------------------------------%n");
	  	
	    }
	    
	    private static void printFieldPrices(String fieldName, int buyCost, int dev1, int dev2, int dev3, int dev4) {
	        System.out.printf("| %-10s | %4d | %5d | %5d | %5d | %5d |%n", 
	            fieldName, buyCost, dev1, dev2, dev3, dev4);
	    }
	
	
}
