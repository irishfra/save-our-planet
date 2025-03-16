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
		
		VolcanicMoon vm = new VolcanicMoon(SquareName.VOLCANIC_MOON_1);
		System.out.println(vm.getCostToBuy()); // 120
		
		Planet p = new Planet(SquareName.PLANET_1);
		System.out.println(p.getCostToBuy()); // 60
		
		Spaceship ss = new Spaceship(SquareName.SPACESHIP_1);
		System.out.println(ss.getCostToBuy()); // 30 
		
		
		
		
		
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
