/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public enum PlayerFontColour {

	PINK("\u001B[38;5;213m"), 
	YELLOW("\u001B[33m"),
	ORANGE("\u001B[38;5;214m"),
	GREEN("\u001B[32m"),
	BLUE("\u001B[34m"),
	RED("\u001B[31m"),
	PURPLE("\u001B[35m"),
	CYAN("\u001B[36m"),
	RESET_COLOUR("\u001B[0m")
	;
	
	private String fontColour;

	public String getFontColour() {
		return fontColour;
	}

	/**
	 * @param fontColour
	 */
	private PlayerFontColour(String fontColour) {
		this.fontColour = fontColour;
	}

	
	
}
