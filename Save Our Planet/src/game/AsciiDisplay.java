/**
 * 
 */
package game;

/**
 * 
 */
public class AsciiDisplay {


	// Method to display the welcome screen
	public static void displayWelcome() {
	        String welcomeArt = """
	              .     .       .  *        .       .       .   *        .        .
	        .       .   *            *        .        *        .       .
	               _        .                    *        .        *      .
	           *  (_)  *           .    WELCOME TO SAVE OUR PLANET!    *  
	               |                 .        *         .       .
	           *  /_\\  *    .      Your Eco Adventure Begins Now!      .
	        .    (o o)              .        *        .       .
	             | - |  .  *    .     Prepare for an Interstellar Journey! 
	            /  |  \\  .     *        .       .   *        .
	          /   ---   \\    .         *        .        *      .
	        /_____________\\        *        .        *        .
	        
	        👽 "Greetings, Ambassadors! Get ready for an epic quest to save our universe!" 👽
	        """;

	        System.out.println(welcomeArt);
	    }

	    // Method to display the winner screen
	    public static void displayWinner(Player winner) {
	        String winnerArt = """
	            
	                .     .  *        .       .       .   *        .        .
	               .      .     *           *        .        *        .
	           .       *      ___      .          *       .      *        .
	               *        .'   '.              ________       .    *    .
	                    _  |       |  *        .'        '.  *      .
	          *       (o\\  |WINNER!|        .  |  YOU ARE  |    *        *
	                  /_'  |_______|           | THE CHAMP |        .
	           .     \\_    (=======)  .     .  ' _________'     *       .
	                   \\____\\ _|_|_/____   *       .      *        .      *
	                .     (__________)      *        .        *        .
	          *      .    /__________\\  .        *        .        *        .
	                 .   (____________)     *       .        *        .

	               ★ ★ ★ CONGRATULATIONS! ★ ★ ★
	            """ 
	            + "  " + winner.getDisplayName() + " " +
	            """
	              HAS THE LOWEST CARBON FOOTPRINT! \n""" + 
	             "You have Carbon Points: " + winner.getCarbonPoints()
				+ " and Sustainium Credits: " + winner.getCredits() + "\n" + """

	        🌌 Thank you for doing your bit to save the planet! 🚀

	                          GAME OVER.
	        """;

	        System.out.println(winnerArt);
	    }


}
