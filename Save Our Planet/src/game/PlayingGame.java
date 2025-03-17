/**
 * 
 */
package game;

/**
 * 
 */
public class PlayingGame {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		Board board = new Board();
		Dice dice = new Dice();
		
		Player player1 = new Player("Bob");
		
		VolcanicMoon vm = new VolcanicMoon(SquareName.VOLCANIC_MOON_1);
		System.out.println(vm.getCostToBuy()); // 120
		
		Planet p = new Planet(SquareName.PLANET_1);
		System.out.println(p.getCostToBuy()); // 60
		
		Spaceship ss = new Spaceship(SquareName.SPACESHIP_1);
		System.out.println(ss.getCostToBuy()); // 30 
		
		System.out.println(board.playerOwnsEntireField(player1, FieldType.PLANET));
		
		System.out.println(board.getFields().get(FieldType.PLANET)); // Print all Planet squares

		
		Planet p1 = (Planet) board.getSquare(2);
		Planet p2 = (Planet) board.getSquare(3);
		Planet p3 = (Planet) board.getSquare(4);
		
		System.out.println("Fields Map: " + board.getFields());
		System.out.println("Planets in Fields Map: " + board.getFields().get(FieldType.PLANET));
		
		p1.setOwner(player1);
		
		System.out.println("Testing development:");
		p1.develop(player1, board); // cannot happen
		
		p2.setOwner(player1);
		p3.setOwner(player1);
		
		System.out.println(board.playerOwnsEntireField(player1, FieldType.PLANET));
	
		// p1.develop(player1, board); // should happen now but needs dev names updated
		
		// Bob takes a turn
		player1.takeTurn(board, dice);
		System.out.println("Current position: " + player1.getPosition());
		
		// Bob takes another turn (trying to get one of his planets to show up)
		player1.takeTurn(board, dice);
		System.out.println("Current position: " + player1.getPosition());
		

		
		// Bob is given his options 
		
		
		
		
		
		String playerName = "Bob";
		
		TypewriterEffect printer = new TypewriterEffect();
		printer.printWithDelay("Welcome to the game, " + playerName, 25);
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		printer.printWithDelay("You start in a galaxy far, far away...", 25);

	}

}
