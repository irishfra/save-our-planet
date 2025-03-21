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
				System.out.println(); // new line for spacing
				
				// map of board and updates is displayed at the start of each turn
				displayBoardMap(board, players);

				System.out.println("\nIt is " + player.getDisplayName() + "'s turn!");

				// takes a turn
				player.takeTurn(board, dice);

				boolean turnOver = false;
			
				while (!turnOver) {
					turnOver = showDynamicMenu(player, board.getSquare(player.getPosition()));
				}
				player.resetTurn(); // Call this at the start of the player's turn
				turnCounter++;
				
				// displays board and updates at the start of each turn
				//displayBoardMap(board, players);
			}
		} while (turnCounter <= totalTurns);
		
		// tells players if and when they run out of turns
		if (turnCounter >= totalTurns) {
			System.out.println("You're out of turns!");
		}
		quitGame(null);
	}

	/**
	 * 
	 */
	public static void setNumberOfPlayersAndNames() {
		int playerInput;
		boolean validInput = false;

		System.out.println("Please enter number of players between 2 and 4:");
		do {
			try {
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
			} catch (NumberFormatException e) {
	            System.out.println("Invalid input. Please enter a valid number between 2 and 4.");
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
			// player.setPosition(totalRoll); was setting players to the position of their roll???

			System.out.println("Player " + playerTally + " rolled " + totalRoll);
			playerTally++;

		}
		System.out.println("Turn order is now: ");
		Collections.sort(players, new CompareValuesForTurnOrder());
		for (Player player : players) {
			System.out.println(player.getDisplayName());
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
		Map<Integer, Runnable> actionMap = new HashMap<>();
		Map<Integer, String> descriptions = new HashMap<>();
		int optionNumber = 1;

	    // Dynamically add context-based actions:
	    if (currentSquare instanceof OwnableSquare ownableSquare && !ownableSquare.isOwned()) {
	        actionMap.put(optionNumber, () -> player.buyArea(ownableSquare, board));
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
		
		// Add "Display All Players' Info" option:
	    actionMap.put(optionNumber, () -> displayAllPlayersInfo(board));
	    descriptions.put(optionNumber++, "Display All Players' Info");

		// Add "End Turn" and "Quit Game" options:
		actionMap.put(optionNumber, () -> System.out.println(player.getName() + " ended their turn."));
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
	        System.out.print("Enter your choice: ");
	        try {
	            int userChoice = Integer.parseInt(sc.nextLine().trim());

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
	                System.out.println("Invalid selection. Please try again.");
	            }
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid input. Please enter a number.");
	        }
	    }
	}

	/**
	 * 
	 */
	public static void quitGame(Player quitter) {
		
		// If quittingPlayer is not null, remove them from the game
	    if (quitter != null) {
	        System.out.println(quitter.getDisplayName() + " has chosen to quit the game ending the game for all players.");
	        players.remove(quitter);
	    }

	    // If no players are left, end the game immediately
	    if (players.isEmpty()) {
	        System.out.println("All players have quit. No winner.");
	        System.exit(0);
	    }
		
		System.out.println("GAME IS OVER!");
		
		// Sort players by their final scores
		Collections.sort(players, new CompareForDeterminingWinner());

		//Print out all player's final scores (only 1 line each so max 4 lines - I think it would be nice to see as a Player)
		System.out.println("Final scores:");
		System.out.println("---------------------------------------------------------");
		for (Player player : players) {
			System.out.println(player.getName() + " - Carbon Points: " + player.getCarbonPoints()
				+ ", Sustainium Credits: " + player.getCredits() + "\n");
		}
		
		// Ouput winner 
		Player winner = players.get(0);
		AsciiDisplay.displayWinner(winner);
		
		System.exit(0); // Immediately stops execution
		
	}

	// need to implement file reader for reading in of rules
	/**
	 * 
	 */
	public static void openRulesMenu() {
	    System.out.println("... Rules Menu ...");
	    System.out.println("1. General Game Rules");
	    System.out.println("2. Property & Development Rules");
	    System.out.println("3. Trading Rules");
	    System.out.println("4. Stealing Rules");
	    System.out.println("0. Go Back to Main Menu");

	    int ruleChoice = Integer.parseInt(sc.nextLine());

	    switch (ruleChoice) {
	        case 1:
	            System.out.println(GameRules.GENERAL_RULES);
	            break;
	        case 2:
	            System.out.println(GameRules.PROPERTY_RULES);
	            break;
	        case 3:
	            System.out.println(GameRules.TRADING_RULES);
	            break;
	        case 4:
	            System.out.println(GameRules.STEALING_RULES);
	            break;
	        case 0:
	            break; // Go back to the main menu
	        default:
	            System.out.println("Invalid selection, please try again.");
	    }
	}
	
	/**
	 * needed for displaying the players info to the menu from the player info displayed start of each turn
	 * @param board
	 */
	public static void displayAllPlayersInfo(Board board) {
	    System.out.println("\n=== All Players' Information ===");
	    for (Player player : players) {
	    	
	        System.out.println("=== Player: " + player.getDisplayName() + " ==="); // Add player's name here
	        player.displayPlayerInfo(board);
	        
	        System.out.println("-----------------------------"); // Separator between players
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
		StringBuilder line = new StringBuilder();
		line.append("----- Map of Board -----\n");
		
		for (int pos = 1; pos <= Board.TOTAL_SQUARES; pos++) {
			Square sq = board.getSquare(pos);

			// Start by building the output line with the square name:
			line.append(pos).append(". ").append(sq.getName().getName());

			// If it's an OwnableSquare, display ownership
			if (sq instanceof OwnableSquare ownable) {
				String ownerName = ownable.isOwned() ? ownable.getOwner().getDisplayName() : "UNOWNED";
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
	
	public static void resellSquare(OwnableSquare square, Player seller, Player buyer) {
	    int squareValue = (square instanceof DevelopableSquare devSquare) 
	                        ? devSquare.getDevelopmentLevelCost() 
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

	private static String promptYesNo(String message) {
	    while (true) {
	        System.out.println(message + " (yes/no): ");
	        String input = sc.nextLine().trim().toLowerCase();
	        if (input.equals("yes") || input.equals("no")) {
	            return input;
	        }
	        System.out.println("Invalid input, please enter 'yes' or 'no'.");
	    }
	}

}
