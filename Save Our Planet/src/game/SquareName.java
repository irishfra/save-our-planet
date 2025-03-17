/**
 * 
 */
package game;

/**
 * 
 */
public enum SquareName {

	START("Galactic Conservation HQ", true, "You rest here and pick up 200 Sustainium Credits"
			+ " to continue your conservation efforts."),
	BLANK("Cosmic Void", true, "This is a dead star, where nothing remains and"
			+ " nothing happens... You must continue your journey to save your planet"
			+ " from the same fate."),
	PLANET_1("Wind Planet", true, "The winds here are strong, and you envision "
			+ "a landscape full of wind farms."),
	PLANET_2("Mining Planet", true, "You admire the variety of rocks and caves "
			+ "here, and can see rich deposits of lithium."),
	PLANET_3("Hydro Planet", true, "This planet's moon creates the fiercest and"
			+ " fastest tides you've ever seen."),
	SPACE_STATION_1("Research & Innovation", false, "This space station has the "
			+ "resources to be developed into a scientific hub."),
	SPACE_STATION_2("Solar Harvesting", false, "This space station is rather close "
			+ "to a giant sun... It's pretty hot here."),
	SPACE_STATION_3("Eco-Habitat Station", true, "There's lots of potential here "
			+ "to work on some conservational projects."),
	SPACESHIP_1("Bioorganic Greenhouse", true, "Organic soil and planters left behind "
			+ "here make the perfect spot to try growing things here again."),
	SPACESHIP_2("Fusion Core Restoration", false, "Fusion cores once abandoned here "
			+ "are salvageable and could still create plenty of energy."),
	VOLCANIC_MOON_1("Inferna Prime", false, "This moon has the most explosive "
			+ "volcanoes in the galaxy."),
	VOLCANIC_MOON_2("Magma Moon", true, "This moon is covered in volcanoes overflowing "
			+ "with slow, steady rivers of magma.")
	;
	
	
	// instance variables
	private String name;
	private boolean useThe; // determines whether 'the' comes before the name in onLanding()
	private String onLandingMessage;
	
	
	/**
	 * Constructor
	 * @param name
	 * @param onLandingMessage
	 */
	private SquareName(String name, boolean useThe, String onLandingMessage) {
		this.name = name;
		this.useThe = useThe;
		this.onLandingMessage = onLandingMessage;
	}
	
    /**
     * @return The formatted name for messages, with "the" if applicable.
     */
    public String getFormattedName() {
        return useThe ? "the " + name : name;
    }

	/**
	 * @return the useThe
	 */
	public boolean isUseThe() {
		return useThe;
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
     * @return The full landing message
     */
    public String getOnLandingMessage() {
        return getFormattedName() + ".\n" + onLandingMessage;
    }

}
