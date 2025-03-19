/**
 * 
 */
package game;

/**
 * 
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
