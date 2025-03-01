/**
 * 
 */
package game;

/**
 * 
 */
public enum SquareName {

	START("Galactic Conservation HQ", "Starting square..."),
	BLANK("Cosmic Void", "This is a blank square..."),
	PLANET_1("Wind Planet", "..."),
	PLANET_2("Mining Planet", "..."),
	PLANET_3("Hydro Planet", "..."),
	SPACE_STATION_1("Research & Innovation", "..."),
	SPACE_STATION_2("Solar Harvesting", "..."),
	SPACE_STATION_3("Eco-Habitat Station", "..."),
	SPACESHIP_1("Bioorganic Greenhouse", "..."),
	SPACESHIP_2("Fusion Core Restoration", "..."),
	VOLCANIC_MOON_1("Inferna Prime", "..."),
	VOLCANIC_MOON_2("Magma Moon", "...")
	
	;
	
	
	// instance variables
	private String name;
	private String onLandingMessage;
	
	
	/**
	 * Constructor
	 * @param name
	 * @param onLandingMessage
	 */
	private SquareName(String name, String onLandingMessage) {
		this.name = name;
		this.onLandingMessage = name;
	}


	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}


	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}


	/**
	 * @return the onLandingMessage
	 */
	public String getOnLandingMessage() {
		return onLandingMessage;
	}


	/**
	 * @param onLandingMessage the onLandingMessage to set
	 */
	public void setOnLandingMessage(String onLandingMessage) {
		this.onLandingMessage = onLandingMessage;
	}
}
