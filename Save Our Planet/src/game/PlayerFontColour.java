/**
 * 
 */
package game;

/**
 * 
 */
public enum PlayerFontColour {

	PINK("\u001B[38;5;213m"), 
	YELLOW("\u001B[33m"),
	ORANGE("\u001B[38;5;214m"),
	GREEN("\u001B[32m"),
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
