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
	 * 
	 */
	public static HashSet<String> usedNames = new HashSet<>();

	public static final int TURN_LIMIT_PER_PLAYER = 20;

	public static final int MINIMUM_PLAYERS_NUMBER = 2;

	public static final int MAXIMUM_PLAYERS_NUMBER = 4;

	public static ArrayList<Player> players = new ArrayList<Player>();
	public static Dice dice = new Dice();
	public static Board board = new Board();
	public static Scanner sc = new Scanner(System.in);

	/**
	 * @param args game run here
	 */
	public static void main(String[] args) {

		System.out.println("Welcome to Save Our Planet!");

		setNumberOfPlayersAndNames();

		int turnCounter = 0;
		int totalTurns = players.size() * TURN_LIMIT_PER_PLAYER;

		establishTurnOrder();

		do {

			for (Player player : players) {
				if (turnCounter >= totalTurns) {
					System.out.println("You're out of turns!");
					break;
				}
				System.out.println("It is " + player.getDisplayName() + "'s turn!");

				displayBoardMap(board, players);

				// takes a turn
				player.takeTurn(board, dice);

				boolean turnOver = false;
			
				while (!turnOver) {
					turnOver = showDynamicMenu(player, board.getSquare(player.getPosition()));
				}
				player.resetTurn(); // Call this at the start of the player's turn
				turnCounter++;
				displayBoardMap(board, players);
			}
		} while (turnCounter <= totalTurns);

		System.out.println("Game is over! Final scores and winner: ");
		Collections.sort(players, new CompareForDeterminingWinner());
		for (Player player : players) {
			System.out.println(player.getName() + " Carbon Points: " + player.getCarbonPoints()
					+ " Sustainium Credits: " + player.getCredits());
		}
	}

	/**
	 * 
	 */
	public static void setNumberOfPlayersAndNames() {
		int playerInput;
		boolean validInput;

		System.out.println("Please enter number of players between 2 and 4:");
		do {
			playerInput = Integer.parseInt(sc.nextLine());
			if (playerInput < MINIMUM_PLAYERS_NUMBER || playerInput > MAXIMUM_PLAYERS_NUMBER) {
				System.out.println("Please enter a number between 2 and 4.");
				validInput = false;
			} else {
				for (int i = 0; i < playerInput; i++) {
					String playerName = validatePlayerName(i + 1);
					Player player = new Player(playerName);
					player.choosePlayerFontColour();
					player.choosePlayerIcon();
					players.add(player);
					System.out.println("Welcome, " + player.getDisplayName() + "!");
				}
				validInput = true;
			}
		} while (!validInput);

		System.out.println("Number of players: " + players.size());
		int playerTally = 1;
		for (Player player : players) {
			System.out.println("Player " + playerTally + " name: " + player.getDisplayName());
			playerTally++;
		}
	}

	/**
	 * 
	 */
	public static String validatePlayerName(int playerNumber) {
		String name;

		while (true) {
			System.out.println("Please enter player " + playerNumber + " name (no spaces recommended):");
			name = sc.nextLine().trim();

			if (usedNames.contains(name)) {
				System.out.println("Sorry, that name is already taken. Please choose another.");
			} else if (name.isEmpty()) {
				System.out.println("Name cannot be empty. Please enter a valid name.");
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
			player.setPosition(totalRoll);

			System.out.println("Player " + playerTally + " rolled " + totalRoll);
			playerTally++;

		}
		System.out.println("Turn order is now: ");
		Collections.sort(players, new CompareValuesForTurnOrder());
		for (Player player : players) {
			System.out.println(player.getDisplayName());
		}
	}

//	/**
//	 * 
//	 * @param availableActions
//	 */
//	public static void displayTurnMenu(Set<Integer> availableActions) {
//		if (availableActions.contains(1))
//			System.out.println("1. Buy Square");
//		if (availableActions.contains(2))
//			System.out.println("2. Develop");
//		if (availableActions.contains(3))
//			System.out.println("3. Invest");
//		if (availableActions.contains(4))
//			System.out.println("4. Attempt Steal");
//		if (availableActions.contains(5))
//			System.out.println("5. Trade");
//		if (availableActions.contains(6))
//			System.out.println("6. Open Rules");
//		if (availableActions.contains(0))
//			System.out.println("0. Quit Game");
//		System.out.println("0. Quit");
//	}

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
		Map<Integer, Runnable> actionMap = new HashMap<>();
		Map<Integer, String> descriptions = new HashMap<>();
		int optionNumber = 1;

	    // Dynamically add context-based actions:
	    if (currentSquare instanceof OwnableSquare ownableSquare && !ownableSquare.isOwned()) {
	        actionMap.put(optionNumber, () -> player.buyArea(ownableSquare));
	        descriptions.put(optionNumber++, "Buy Area");
	    }
	    
	    if (currentSquare instanceof DevelopableSquare developableSquare
	            && developableSquare.isOwnedBy(player)
	            && board.playerOwnsEntireField(player, developableSquare.getFieldType())
	            && developableSquare.getDevelopmentLevel() < DevelopableSquare.MAXIMUM_DEVELOPMENT_LEVEL) {

	        // Only allow developing if the player hasn't developed this turn
	        if (!player.hasDevelopedThisTurn()) {
	            actionMap.put(optionNumber, () -> {
	                developableSquare.develop(player, board);
	                player.setHasDevelopedThisTurn(true); // Prevent further development this turn
	                System.out.println("Development successful!");
	            });
	            descriptions.put(optionNumber++, "Develop Area");
	        }
	    }

	    // Only show Invest in Development or Steal if both options are available
	    
	    if (!player.isHasInvestedOrStolenThisTurn()) { // Only show options if neither has been used
	        if (currentSquare instanceof DevelopableSquare developableSquare
	                && developableSquare.isOwned()
	                && !developableSquare.isOwnedBy(player)
	                && developableSquare.getDevelopmentLevel() > 0) {
	            actionMap.put(optionNumber, () -> {
	                player.investInDevelopment(developableSquare);
	                player.setHasInvestedOrStolenThisTurn(true); // Disable both actions
	                System.out.println("You have invested in development. This action is now locked for this turn.");
	            });
	            descriptions.put(optionNumber++, "Invest in Development");
	        }

	        if (currentSquare instanceof OwnableSquare ownableSquare
	                && ownableSquare.isOwned()
	                && !ownableSquare.isOwnedBy(player)) {
	            actionMap.put(optionNumber, () -> {
	                player.attemptSteal(ownableSquare.getOwner(), ownableSquare, dice);
	                player.setHasInvestedOrStolenThisTurn(true); // Disable both actions
	                System.out.println("You attempted a steal. This action is now locked for this turn.");
	            });
	            descriptions.put(optionNumber++, "Attempt Steal");
	        }
	    }

		// Add always-available actions:
		actionMap.put(optionNumber, GameEngine::openRulesMenu);
		descriptions.put(optionNumber++, "Open Rules");

		// Add "End Turn" and "Quit Game" options:
		actionMap.put(optionNumber, () -> System.out.println(player.getName() + " ended their turn."));
		descriptions.put(optionNumber++, "End Turn");

		actionMap.put(optionNumber, GameEngine::quitGame);
		descriptions.put(optionNumber, "Quit Game");

		// Print the full dynamic menu:
		descriptions.forEach((key, desc) -> System.out.println(key + ". " + desc));

		// Handle input:
		System.out.print("Enter your choice: ");
		int userChoice = Integer.parseInt(sc.nextLine());

		Runnable chosenAction = actionMap.get(userChoice);
		if (chosenAction != null) {
			chosenAction.run();

			// If they picked "End Turn" or "Quit Game," end their turn or game:
			String selectedAction = descriptions.get(userChoice);
			if (selectedAction.equals("End Turn")) {
				return true; // End turn
			} else if (selectedAction.equals("Quit Game")) {
				System.exit(0); // Quit entire game
			}
		} else {
			System.out.println("Invalid selection.");
		}

		return false; // Continue turn if no end/quit triggered
	}

	/**
	 * 
	 */
	public static void quitGame() {
		System.out.println("A player has chosen to quit the game. Ending the game for all players.");
		System.exit(0); // Immediately stops execution
	}

	// need to implement file reader for reading in of rules
	/**
	 * 
	 */
	public static void openRulesMenu() {

		boolean readingRules = true;

		while (readingRules) {
			System.out.println("Rules Menu:");
			System.out.println("1. General Game Rules");
			System.out.println("2. Property & Development Rules");
			System.out.println("3. Trading Rules");
			System.out.println("4. Stealing Rules");
			System.out.println("0. Go Back to Main Menu");

			int ruleChoice = sc.nextInt();

			switch (ruleChoice) {
			case 1:
				System.out.println("General Game Rules: [Insert Rules Here]");
				break;
			case 2:
				System.out.println("Property & Development Rules: [Insert Rules Here]");
				break;
			case 3:
				System.out.println("Trading Rules: [Insert Rules Here]");
				break;
			case 4:
				System.out.println("Stealing Rules: [Insert Rules Here]");
				break;
			case 0:
				readingRules = false;
				break;
			default:
				System.out.println("Invalid selection, please try again.");
			}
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
		for (int pos = 1; pos <= Board.TOTAL_SQUARES; pos++) {
			Square sq = board.getSquare(pos);

			// Start by building the output line with the square name:
			StringBuilder line = new StringBuilder();
			line.append(pos).append(". ").append(sq.getName().getName());

			// If it's an OwnableSquare, display ownership
			if (sq instanceof OwnableSquare ownable) {
				String ownerName = ownable.isOwned() ? ownable.getOwner().getDisplayName() : "Unowned";
				line.append(" | ").append(ownerName);
			}

			// If it's a DevelopableSquare, display dev level
			if (sq instanceof DevelopableSquare devSq) {
				if(devSq.getDevelopmentLevel() == DevelopableSquare.BASE_DEVELOPMENT_LEVEL) {
					line.append("");
				} else {
					line.append(" | Dev Level: ").append(devSq.getDevelopmentLevel());
				}
			}

			System.out.println(line.toString());
		}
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
	        System.out.println(message);
	        try {
	            int input = Integer.parseInt(sc.nextLine());
	            if (input >= min && input <= max) {
	                return input;
	            } else {
	                System.out.println("Please enter a number between " + min + " and " + max + ".");
	            }
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid input. Please enter a number.");
	        }
	    }
	}

}
