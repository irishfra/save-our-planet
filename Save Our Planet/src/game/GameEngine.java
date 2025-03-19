/**
 * 
 */
package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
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
	public static ArrayList<Player> players = new ArrayList<Player>();
	public static Dice dice = new Dice();
	public static Player player;
	public static Board board = new Board();
	public static Scanner sc = new Scanner(System.in);

	/**
	 * @param args game run here
	 */
	public static void main(String[] args) {

		System.out.println("Welcome to the game!");

		setNumberOfPlayersAndNames();

		int turnCounter = 0;
		int totalTurns = players.size() * TURN_LIMIT_PER_PLAYER;

		establishTurnOrder();

		board.setUpBoard();

		do {

			for (Player player : players) {
				if (turnCounter >= totalTurns) {
					System.out.println("You're out of turns!");
					break;
				}
				System.out.println("\nIt is " + player.getName() + "'s turn!");

				// takes a turn
				player.takeTurn(board, dice);

				boolean turnOver = false;
				// Set<Integer> availableActions = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
				// Player starts with all actions

				// print tax they need to pay if necessary

				// print player data

				// Display Menu

//				while (!turnOver) {
//					System.out.println("Please select from the following options:");
//					showDynamicMenu(player, board.getSquare(player.getPosition())); // Display only valid options
//					int userInput = Integer.parseInt(sc.nextLine());
//
//					if (!availableActions.contains(userInput)) {
//						System.out.println("Invalid choice or action already used. Try again.");
//						continue; // Prevents invalid input from affecting turn
//					}
//
//					switch (userInput) {
//					case 1: // buy
//						// unsure how to access space value
//						OwnableSquare ownableSquare = board.getOwnableSquareAtPlayerPosition(player);
//						if (ownableSquare != null) {
//							player.buyArea(ownableSquare);
//							turnOver = true;
//						} else {
//							System.out.println("This square cannot be bought.");
//						}
//						// is the credit update housed here or in method call?
//						// player.spendSustainiumCredits(0);
//						availableActions.remove(2);
//					case 2: // Develop
//
//						availableActions.remove(3);
//						break;
//
//					case 3: // Invest
//						// again, unsure of accessing value
//						DevelopableSquare developableSquare = board.getDevelopableSquareAtPlayerPosition(player);
//						if (developableSquare != null && developableSquare
//								.getDevelopmentLevel() != DevelopableSquare.BASE_DEVELOPMENT_LEVEL) {
//							player.investInDevelopment(developableSquare);
//						} else {
//							System.out.println("This square cannot be developed.");
//						}
//
//						availableActions.remove(4);
//						break;
//
//					case 4: // Attempt Steal
//						ownableSquare = board.getOwnableSquareAtPlayerPosition(player);
//						if (ownableSquare != null) {
//							player.attemptSteal(ownableSquare.getOwner(), ownableSquare, dice);
//						} else {
//							System.out.println("This square cannot be bought.");
//						}
//
//						availableActions.remove(5);
//						break;
//
//					case 5: // Trade
//						// unsure where trading interface is accessed, not currently linked with player
//						// actions
//
//						availableActions.remove(6);
//						break;
//
//					case 6: // Open Rules
//						openRulesMenu();
//
//						break;
//
//					case 0: // Quit
//						System.out.println(player.getName() + " has quit the game.");
//						turnOver = true;
//						break;
//
//					default:
//						System.out.println("Invalid input. Please try again.");
//					}
//				}
				while (!turnOver) {
				    turnOver = showDynamicMenu(player, board.getSquare(player.getPosition()));
				}

				turnCounter++;
			}
		} while (turnCounter <= totalTurns);

		System.out.println("Game is over! Final scores and winner: ");
		Collections.sort(players, new CompareForDeterminingWinner());
		for (Player player : players) {
			System.out.println(player.getName()+" Carbon Points: "+player.getCarbonPoints()+" Sustainium Credits: "+player.getCredits());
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
	        if (playerInput < 2 || playerInput > 4) {
	            System.out.println("Please enter a number between 2 and 4.");
	            validInput = false;
	        } else {
	            for (int i = 0; i < playerInput; i++) {
	                String playerName = validatePlayerName(i + 1);
	                players.add(new Player(playerName));
	                System.out.println("Welcome, " + playerName + "!");
	            }
	            validInput = true;
	        }
	    } while (!validInput);

	    System.out.println("Number of players: " + players.size());
	    int playerTally = 1;
	    for (Player player : players) {
	        System.out.println("Player " + playerTally + " name: " + player.getName());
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
			System.out.println(player.getName());

		}
		// resetting each player back to 0
		for (Player player : players) {
			player.setPosition(1);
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
	        actionMap.put(optionNumber, () -> developableSquare.develop(player, board));
	        descriptions.put(optionNumber++, "Develop Area");
	    }

	    if (currentSquare instanceof DevelopableSquare developableSquare
	            && developableSquare.isOwned()
	            && !developableSquare.isOwnedBy(player)
	            && developableSquare.getDevelopmentLevel() > 0) {
	        actionMap.put(optionNumber, () -> player.investInDevelopment(developableSquare));
	        descriptions.put(optionNumber++, "Invest in Development");
	    }

	    if (currentSquare instanceof OwnableSquare ownableSquare
	            && ownableSquare.isOwned()
	            && !ownableSquare.isOwnedBy(player)) {
	        actionMap.put(optionNumber, () -> player.attemptSteal(ownableSquare.getOwner(), ownableSquare, dice));
	        descriptions.put(optionNumber++, "Attempt Steal");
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
	 * needed for displaying the players info to the menu from the plauer info displayed start of each turn
	 * @param board
	 */
	public static void displayAllPlayersInfo(Board board) {
	    System.out.println("\n=== All Players' Information ===");
	    for (Player player : players) {
	    	
	        System.out.println("=== Player: " + player.getName() + " ==="); // Add player's name here
	        player.displayPlayerInfo(board);
	        
	        System.out.println("-----------------------------"); // Separator between players
	    }
	}

}
