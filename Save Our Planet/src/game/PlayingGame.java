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
		
		Player player1 = new Player("Bob");
		
		
		
		
		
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
