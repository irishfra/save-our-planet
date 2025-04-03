/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public enum PlayerIcon {
	
	ROCKET("\uD83D\uDE80"),
	ALIEN("\uD83D\uDC7D"),
	STAR("\u2B50"),
	COMET("\u2604\uFE0F")
	;
	
	private String iconCode;

	/**
	 * @param iconCode
	 */
	private PlayerIcon(String iconCode) {
		this.iconCode = iconCode;
	}

	public String getIconCode() {
		return iconCode;
	}

}
