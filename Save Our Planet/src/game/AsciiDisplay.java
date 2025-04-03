/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 * 
 * AI was used to generate all ASCII art.
 */
public class AsciiDisplay {


	// Method to display the welcome screen
	public String getWelcomeArt() {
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

	        return welcomeArt;
	    }

	    // Method to display the winner screen
	    public String getWinnerArt(Player winner) {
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
	              YOU ARE THE WINNER! \n""" + 
	             "You have Carbon Points: " + winner.getCarbonPoints()
				+ " and Sustainium Credits: " + winner.getCredits() + "\n" + """

	        🌌 Thank you for doing your bit to save the planet! 🚀

	                          GAME OVER.
	        """;

	        return winnerArt;
	    }


}
