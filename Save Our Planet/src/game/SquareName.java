/**
 * 
 */
package game;

import java.util.Collections;
import java.util.List;

/**
 * 
 */
public enum SquareName {

	START("Galactic Conservation HQ", 
			Collections.emptyList(), // no dev names
			true, "You rest here and pick up 200 Sustainium Credits"
			+ " to continue your conservation efforts."),
	BLANK("Cosmic Void", 
			Collections.emptyList(), // no dev names
			true, "This is a dead star, where nothing remains and"
			+ " nothing happens... You must continue your journey to save your planet"
			+ " from the same fate."),
	PLANET_1("Wind Planet", 
			List.of("Basic Turbine", "Efficient Wind Turbine", "Wind Farm", "Cyclone Core Plant"),
			true, "The winds here are strong, and you envision "
			+ "a landscape full of wind farms."),
	PLANET_2("Mining Planet",
			List.of("Small Lithium Mining Operation", "Improved Lithium Mining Facility", "Advanced Lithium Extraction", "Eco Core Extraction"),
			true, "You admire the variety of rocks and caves "
			+ "here, and can see rich deposits of lithium."),
	PLANET_3("Hydro Planet", 
			List.of("Water Mill", "Hydro Plant", "Hydro Facility", "Ocean Force Generator"),
			true, "This planet's moon creates the fiercest and"
			+ " fastest tides you've ever seen."),
	SPACE_STATION_1("Alpha Station - Research & Innovation", 
			List.of("Green Nano-Tech Lab", "AI Climate Control Centre", "Quantum Resource Synthesiser", "Future Energy Nexus"),
			false, "This space station has the "
			+ "resources to be developed into a scientific hub."),
	SPACE_STATION_2("Delta Station - Solar Harvesting", 
			List.of("Solar Panels", "Energy Storage Batteries", "Solar Flare Management System", "Solar Energy Command Hub"),
			false, "This space station is rather close "
			+ "to a giant sun... It's pretty hot here."),
	SPACE_STATION_3("Beta Station - Eco-Habitat Station", 
			List.of("Hydroponic Farms", "Atmospheric Regulator", "Zero Waste Processing Lab", "Sustainable Ecosphere Complex"),
			true, "There's lots of potential here "
			+ "to work on some conservational projects."),
	SPACESHIP_1("Infinity calss Ship - Bioorganic Greenhouse",
			List.of("Seed Nursery", "Cross-Species Genetics", "Bio-Harvest Hub", "Terra Bloom"),
			true, "Organic soil and planters left behind "
			+ "here make the perfect spot to try growing things here again."),
	SPACESHIP_2("Deadalus class Ship - Fusion Core Restoration",
			List.of("Plasma Flow Stabiliser", "Core Rebuild", "Stellar Fusion List", "Novacore Powerplant"),
			false, "Fusion cores once abandoned here "
			+ "are salvageable and could still create plenty of energy."),
	VOLCANIC_MOON_1("Volcanic Moon - Inferna Prime",
			List.of("Pyrovolt Reactor", "Volcanic Engine", "Sulphur Vent Harvestor", "Molten Grid Array"),
			false, "This moon has the most explosive "
			+ "volcanoes in the galaxy."),
	VOLCANIC_MOON_2("Volcanic Moon - Magma Moon",
			List.of("Steam Vent Trap", "Deep Core Tap", "Lava Flow Generator", "Magma Core Matrix"),
			true, "This moon is covered in volcanoes overflowing "
			+ "with slow, steady rivers of magma.")
	;

	private String name;
	private final List<String> developmentNames;
	private boolean useThe; // determines whether 'the' comes before the name in onLanding()
	private String onLandingMessage;
	
	
	/**
	 * Constructor
	 * @param name
	 * @param onLandingMessage
	 */
	private SquareName(String name, List<String> developmentNames, boolean useThe, String onLandingMessage) {
		this.name = name;
		this.developmentNames = developmentNames;
		this.useThe = useThe;
		this.onLandingMessage = onLandingMessage;
	}
	
	// instance variables
	/**
	 * @return the developmentNames
	 */
	public List<String> getDevelopmentNames() {
		return developmentNames;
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
     * @return The full landing message
     */
    public String getOnLandingMessage() {
        return getFormattedName() + ".\n" + onLandingMessage;
    }

}
