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
 * @author josh runs game
 */
public class GameEngine {

	/**
	 * Typewriter effect to print selected text in the game with a delay such that
	 * it is easy to follow.
	 */
	public static final TypewriterEffect typewriter = new TypewriterEffect();

	public static final int DEFAULT_TEXT_DELAY_SPEED = 0; // 20

	/**
	 * 
	 */
	public static HashSet<String> usedNames = new HashSet<>();

	public static final int TURN_LIMIT_PER_PLAYER = 20;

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

		setNumberOfPlayersAndNames();

		int turnCounter = 0;
		int totalTurns = players.size() * TURN_LIMIT_PER_PLAYER;

		establishTurnOrder();

		do {

			for (Player player : players) {
				System.out.println(); // new line for spacing

				// map of board and updates is displayed at the start of each turn
				displayBoardMap(board, players);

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
						validInput = true;
					}
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid number between 2 and 4.");
			}
		} while (!validInput);

		typewriter.printWithDelay("Number of players: " + players.size(), DEFAULT_TEXT_DELAY_SPEED);
		int playerTally = 1;
		for (Player player : players) {
			typewriter.printWithDelay("Player " + playerTally + " name: " + player.getDisplayName(),
					DEFAULT_TEXT_DELAY_SPEED);
			playerTally++;
		}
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

		int playerTally = 1;
		Set<Integer> rolledValues = new HashSet<>();

		for (Player player : players) {
			int totalRoll;
			do {
				int[] diceRoll = dice.rollDice();
				totalRoll = diceRoll[0] + diceRoll[1];
			} while (rolledValues.contains(totalRoll)); // Keep rolling if value is already taken

			rolledValues.add(totalRoll); // Store unique roll
			player.setTurnOrderRoll(totalRoll); // this is what gets compared

			typewriter.printWithDelay("Player " + playerTally + " rolled " + totalRoll, DEFAULT_TEXT_DELAY_SPEED);
			playerTally++;

		}
		typewriter.printWithDelay("Turn order is now: ", DEFAULT_TEXT_DELAY_SPEED);
		Collections.sort(players, new CompareValuesForTurnOrder());
		for (Player player : players) {
			typewriter.printWithDelay(player.getDisplayName(), DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	// Create a class to hold the flags for the turn
	/**
	 * 
	 */
	class TurnFlags {
		boolean canInvestInDevelopment = true;
		boolean canAttemptSteal = true;
	}

	/**
	 * 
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
	    
	    if (playerHasDevelopableSquares(player)) {
            actionMap.put(optionNumber, () -> developAnySquare(player));
            descriptions.put(optionNumber++, "Develop Square");
        }
	    
	 // Add "Develop Square" option if the player owns the square and can develop it
	    if (currentSquare instanceof DevelopableSquare developableSquare
	            && developableSquare.isOwnedBy(player)
	            && board.playerOwnsEntireField(player, developableSquare.getFieldType())
	            && developableSquare.getDevelopmentLevel() < DevelopableSquare.MAXIMUM_DEVELOPMENT_LEVEL) {

	        System.out.println("Player " + player.getDisplayName() + " can develop " + developableSquare.getName().getName());

	        if (!player.hasDevelopedThisTurn()) {
	            System.out.println("Development cost: " + developableSquare.getDevelopmentCost() + " credits.");
	            System.out.println("Current development level: " + developableSquare.getDevelopmentLevel());

	            // Add null check for developmentNames
	            if (developableSquare.getDevelopmentNames() != null && !developableSquare.getDevelopmentNames().isEmpty()) {
	                System.out.println("Next development level: " + developableSquare.getDevelopmentNames().get(developableSquare.getDevelopmentLevel()+1));
	            } else {
	                System.out.println("No further development names available for " + developableSquare.getName().getName());
	            }
	            
	            // Add "Develop Square" option to the menu
				actionMap.put(optionNumber, () -> {
					developableSquare.develop(player, board);
					player.setHasDevelopedThisTurn(true); // Prevent further development this turn
					typewriter.printWithDelay("Development successful!", DEFAULT_TEXT_DELAY_SPEED);
				});
				descriptions.put(optionNumber++, "Develop Square");
			} else {
				typewriter.printWithDelay("Player " + player.getDisplayName() + " has already developed a square this turn.", DEFAULT_TEXT_DELAY_SPEED);
	        }
		}

		// Only show Invest in Development or Steal if both options are available

		if (!player.isHasInvestedOrStolenThisTurn()) { // Only show options if neither has been used
			if (currentSquare instanceof DevelopableSquare developableSquare && developableSquare.isOwned()
					&& !developableSquare.isOwnedBy(player) && developableSquare.getDevelopmentLevel() > 0) {
				actionMap.put(optionNumber, () -> {
					player.investInDevelopment(developableSquare);
					player.setHasInvestedOrStolenThisTurn(true); // Disable both actions
					typewriter.printWithDelay(
							"You have invested in development. This action is now locked for this turn.",
							DEFAULT_TEXT_DELAY_SPEED);
				});
				descriptions.put(optionNumber++, "Invest in Development");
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

		if (playerHasOwnedSquares(player)) {
			actionMap.put(optionNumber, () -> initiateTradeAnySquare(player));
			descriptions.put(optionNumber++, "Trade Any Square");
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
			if (userChoice.equals("yes")) {
				quitGame(player);
			} else {
				System.out.println("Quit canceled. Returning to game.");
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
	        typewriter.printWithDelay(quitter.getDisplayName() + " has chosen to quit the game, ending the game for all players.",
	                DEFAULT_TEXT_DELAY_SPEED);
	    }

		//If no players are left, end the game immediately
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
	    
		//Print out all player's final scores (only 1 line each so max 4 lines - I think it would be nice to see as a Player)
		System.out.println("Final scores:");
		System.out.println("---------------------------------------------------------");
		for (Player player : players) {
			System.out.println(player.getName() + " - Carbon Points: " + player.getCarbonPoints()
				+ ", Sustainium Credits: " + player.getCredits() + "\n");
		}

	    // Print winner ASCII art
	    typewriter.printWithDelay(ascii.getWinnerArt(winner), DEFAULT_TEXT_DELAY_SPEED);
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
		System.out.println("3. Trading Rules");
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
			typewriter.printWithDelay(GameRules.TRADING_RULES, DEFAULT_TEXT_DELAY_SPEED);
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
			typewriter.printWithDelay("=== Player: " + player.getDisplayName() + " ===", DEFAULT_TEXT_DELAY_SPEED);
			player.displayPlayerInfo(board);
			// Separator between players
			typewriter.printWithDelay("-----------------------------", DEFAULT_TEXT_DELAY_SPEED);
		}
	}

	/**
	 * 
	 * @param board
	 * @param players
	 */
//	public static void displayBoardMap(Board board, List<Player> players) {
//		StringBuilder sb = new StringBuilder();
//		
//		int index = 1; // first square in map
//		String ownershipInfo = "";
//		String developmentInfo = "";
//		
//		for(Square square : board.getSquares()) {
//			sb.append(index++ + ". " + square.getName().getName() + ownershipInfo + developmentInfo);
//			
//			// prints owner name if owned
//			if(square instanceof OwnableSquare ownableSquare) {
//				if(ownableSquare.isOwned()) {
//					ownershipInfo = String.format(" (%s) ", ownableSquare.getOwner().getName());
//				}
//			}
//			
//			// prints development level
//			if(square instanceof DevelopableSquare developableSquare) {
//				developmentInfo = String.format(" (Dev level: %d) ", developableSquare.getDevelopmentLevel());
//			}
//			
//			sb.append("\n"); // new line for each square
//		}
//		// TypewriterEffect te = new TypewriterEffect();
//		// te.printWithDelay(sb.toString(), 10);
//		System.out.println(sb.toString());
//	}
//	

	public static void displayBoardMap(Board board, List<Player> players) {
		typewriter.printWithDelay("Displaying board...", DEFAULT_TEXT_DELAY_SPEED);
		takePrintingBreak(500);

		StringBuilder line = new StringBuilder();
		line.append("----- Map of Board -----\n");

		for (int pos = 1; pos <= Board.TOTAL_SQUARES; pos++) {
			Square sq = board.getSquare(pos);

			// Start by building the output line with the square name:
			line.append(pos).append(". ").append(sq.getName().getName());

			// displaying field names for those areas whose fields are less clear
			if (sq instanceof DevelopableSquare devSq) {
				if (devSq.getFieldType() != FieldType.PLANET) {
					line.append(" (" + devSq.getFieldType().getName() + ") ");
				}
			}

			// If it's an OwnableSquare, display ownership
			if (sq instanceof OwnableSquare ownable) {
				String ownerName = ownable.isOwned() ? ownable.getOwner().getDisplayName() : "UNOWNED";
				line.append(" | ").append(ownerName);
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
		line.append("-------------------------");
		System.out.println(line.toString());
	}

	/**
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

	public static void resellSquare(OwnableSquare square, Player seller, Player buyer) {
		int squareValue = (square instanceof DevelopableSquare devSquare) ? devSquare.getTotalDevelopmentValue()
				: square.getCostToBuy();

		System.out.printf("%nThe cost of %s is %d credits.%n", square.getName(), squareValue);

		String buyerDecision = promptYesNo(buyer.getDisplayName() + ", would you like to buy this square?");
		String sellerDecision = promptYesNo(seller.getDisplayName() + ", do you agree to sell this square?");

		if (buyerDecision.equals("yes") && sellerDecision.equals("yes")) {
			if (buyer.getCredits() >= squareValue) {
				buyer.spendSustainiumCredits(squareValue);
				seller.earnSustainiumCredits(squareValue);
				square.setOwner(buyer);
				System.out.printf("%nTrade complete! %s now owns %s.%n", buyer.getDisplayName(), square.getName());
			} else {
				System.out.println(buyer.getDisplayName() + " does not have enough credits.");
			}
		} else {
			System.out.println("Trade cancelled by one or both parties.");
		}
	}

	public static String promptYesNo(String message) {
		while (true) {
			typewriter.printWithDelay(message + " (yes/no): ", DEFAULT_TEXT_DELAY_SPEED);
			String input = sc.nextLine().trim().toLowerCase();
			if (input.equals("yes") || input.equals("no")) {
				return input;
			}
			typewriter.printWithDelay("Invalid input, please enter 'yes' or 'no'.", DEFAULT_TEXT_DELAY_SPEED);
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
	public static void initiateTradeAnySquare(Player seller) {
		System.out.println("\n=== Trade Any Square ===");
		System.out.println("Select squares to trade (comma-separated numbers):");

		// Display all squares owned by the player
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
			System.out.println("You don't own any squares to trade.");
			return;
		}

		// Get the player's choice of squares to trade
		System.out.print("Enter the numbers of the squares to trade (e.g., 1,2,3): ");
		String squareChoices = sc.nextLine().trim();
		String[] choices = squareChoices.split(",");

		List<OwnableSquare> squaresToTrade = new ArrayList<>();
		for (String choice : choices) {
			try {
				int squareChoice = Integer.parseInt(choice.trim()) - 1;
				if (squareChoice >= 0 && squareChoice < ownedSquares.size()) {
					squaresToTrade.add(ownedSquares.get(squareChoice));
				} else {
					System.out.println("Invalid choice: " + choice);
					return;
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input: " + choice);
				return;
			}
		}

		// Get the player's choice of credits to include in the trade
		int creditsToTrade = promptForValidInt("Enter the number of credits to include in the trade (0 for none):", 0,
				seller.getCredits(), sc);


		// Select a buyer
		System.out.println("Select a buyer:");
		for (int i = 0; i < players.size(); i++) {
			Player player = players.get(i);
			if (!player.equals(seller)) {
				System.out.println((i + 1) + ". " + player.getDisplayName());
			}
		}

		int buyerChoice = promptForValidInt("Enter the number of the buyer:", 1, players.size(), sc);
		Player buyer = players.get(buyerChoice - 1);


		// Display trade details to the buyer
		System.out.println("\n=== Trade Proposal ===");
		System.out.println("Seller: " + seller.getDisplayName());
		System.out.println("Buyer: " + buyer.getDisplayName());
		System.out.println("Squares to trade:");
		for (OwnableSquare square : squaresToTrade) {
			System.out.println("- " + square.getName().getName());
		}
		if (creditsToTrade > 0) {
			System.out.println("Credits included in trade: " + creditsToTrade);
		}

		// Ask the buyer to accept or decline the trade
		String buyerDecision = promptYesNo(buyer.getDisplayName() + ", do you accept this trade?");
		if (!buyerDecision.equals("yes")) {
			System.out.println("Trade declined by " + buyer.getDisplayName() + ". Trade canceled.");
			return;
		}

		// Confirm trade with the seller
		String sellerDecision = promptYesNo(seller.getDisplayName() + ", do you confirm this trade?");
		if (!sellerDecision.equals("yes")) {
			System.out.println("Trade canceled by " + seller.getDisplayName() + ".");
			return;
		}

		// Execute the trade
		// Transfer squares
		for (OwnableSquare square : squaresToTrade) {
			square.setOwner(buyer);
			System.out.println(square.getName().getName() + " is now owned by " + buyer.getDisplayName());
		}

		// Transfer credits
		if (creditsToTrade > 0) {
			seller.spendSustainiumCredits(creditsToTrade);
			buyer.earnSustainiumCredits(creditsToTrade);
			System.out.println(creditsToTrade + " credits transferred from " + seller.getDisplayName() + " to "
					+ buyer.getDisplayName());
		}

		System.out.println("Trade complete!");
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
	        if (square instanceof DevelopableSquare developableSquare
	                && developableSquare.isOwnedBy(player)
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
	public static void developAnySquare(Player player) {
	    System.out.println("\n=== Develop Any Square ===");
	    System.out.println("Select a square to develop:");

	    // Display all developable squares owned by the player
	    List<DevelopableSquare> developableSquares = new ArrayList<>();
	    int index = 1;
	    for (Square square : board.getSquares()) {
	        if (square instanceof DevelopableSquare developableSquare
	                && developableSquare.isOwnedBy(player)
	                && board.playerOwnsEntireField(player, developableSquare.getFieldType())
	                && developableSquare.getDevelopmentLevel() < DevelopableSquare.MAXIMUM_DEVELOPMENT_LEVEL) {
	            System.out.println(index + ". " + developableSquare.getName().getName() + " (Development Level: " + developableSquare.getDevelopmentLevel() + ")");
	            developableSquares.add(developableSquare);
	            index++;
	        }
	    }

	    if (developableSquares.isEmpty()) {
	        System.out.println("You do not own any squares that can be developed.");
	        return;
	    }

	    // Get the player's choice
	    int choice = promptForValidInt("Enter the number of the square to develop:", 1, developableSquares.size(), sc);
	    DevelopableSquare selectedSquare = developableSquares.get(choice - 1);

	    // Develop the selected square
	    selectedSquare.develop(player, board);
	}
	

   
}
