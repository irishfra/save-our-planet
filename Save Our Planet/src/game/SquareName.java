/**
 * 
 */
package game;

import java.util.Collections;
import java.util.List;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 * 
 * AI was heavily used in this class to advise on the use of the 'useThe' boolean instance 
 * variable, as well as the incorporation of development names into this class to link them
 * directly with their respective area and area name.
 */
public enum SquareName {

	START("Galactic Conservation HQ", 
			Collections.emptyList(), // no dev names
			true, "You rest here and pick up your Sustainium Credits"
			+ " to continue your conservation efforts.",
			Collections.emptyList()), // no other messages
	BLANK("Cosmic Void", 
			Collections.emptyList(), // no dev names
			true, "This is a dead star, where nothing remains and"
			+ " nothing happens...\nYou must continue your journey to save your planet"
			+ " from the same fate.",
			Collections.emptyList()),
	PLANET_1("Zephyr Prime", 
			List.of("Basic Turbine", "Efficient Wind Turbine", "Wind Farm", "Cyclone Core Plant"),
			false, "The winds here are strong, and you envision "
			+ "a landscape full of wind farms.",
			List.of(
					"Rolling hills and steep plateaus are battered by strong winds.",
					"You see a small cluster of wind turbines spinning rapidly.",
					"More and more wind turbines stand tall against the skyline here.",
					"The wind farm here stretches as far as the eye can see.",
					"A magnificent Cyclone Core Plant sustainably powers the whole planet on wind power now."
					)),
	PLANET_2("Draconis Core",
			List.of("Small Lithium Mining Operation", "Improved Lithium Mining Facility", "Advanced Lithium Extraction", "Eco Core Extraction"),
			true, "You admire the variety of rocks and caves "
			+ "here, and can see rich deposits of lithium.",
	List.of(
			"You are curious to explore the variety of caves and quarries here.",
			"Small deposits of lithium have been discovered in the rocks of this planet.",
			"Mining operations here have led to the discovery of abandoned lithium mines.",
			"Rich deposits of lithium are self-powering further mining efforts.",
			"The Eco Core Extraction is established here, where lithium is used and recycled by all."
			)),
	PLANET_3("Aquanova", 
			List.of("Water Mill", "Hydro Plant", "Hydro Facility", "Ocean Force Generator"),
			false, "This planet's moon creates the fiercest and"
			+ " fastest tides you've ever seen.",
	List.of(
			"This planet's moon creates the fiercest and fastest tides you've ever seen.",
			"A small water mill is working hard to harness some of the hydropower.",
			"The water mill has successfully been scaled up to a grand hydropower plant.",
			"Efficient hydropower facilities ensure the full power of the tide is captured.",
			"The Ocean Force Generator here continues to create years' worth of hydroelectricity."
			)),
	SPACE_STATION_1("Research & Innovation", 
			List.of("Green Nano-Tech Lab", "AI Climate Control Centre", "Quantum Resource Synthesiser", "Future Energy Nexus"),
			false, "This space station has the "
			+ "resources to be developed into a scientific hub.",
	List.of(
			"This space station has the resources to be developed into a scientific hub.",
			"A group of scientists are commencing research on green nanotechnologies.",
			"Artificial Intelligence is being used to predict climate change and prevent disaster.",
			"As the hub grows, physicists and other great minds are researching sustainable materials at the quantum level.",
			"Breakthroughs are regularly being made here to innovate novel renewable energy sources."
			)),
	SPACE_STATION_2("Solar Harvesting", 
			List.of("Solar Panels", "Energy Storage Batteries", "Solar Flare Management System", "Solar Energy Command Hub"),
			false, "This space station is rather close "
			+ "to a giant sun... It's pretty hot here.",
	List.of(
			"This space station is rather close to a giant sun... It's pretty hot here.",
			"Solar panels surround the space station to soak up all the sun's energy.",
			"Surplus solar energy is being stored in the new energy storage batteries on board.",
			"Extreme surges of energy from solar flares are now captured and stored here.",
			"This space station now funnels solar energy across the universe to reach all who need it."
			)),
	SPACE_STATION_3("Eco-Habitat Station", 
			List.of("Hydroponic Farms", "Atmospheric Regulator", "Zero Waste Processing Lab", "Sustainable Ecosphere Complex"),
			true, "There's lots of potential here "
			+ "to work on some ecological projects.",
	List.of(
			"There's lots of potential here to work on some ecological projects.",
			"Humble rows of hydroponic farms have been set up to grow fresh vegetables.",
			"The installation of an atmospheric regulation system efficiently recycles gases.",
			"On board, researchers are using the lab to explore zero waste processing of materials.",
			"This space station has become a fantastic example of a self-sustaining ecosystem."
			)),
	SPACESHIP_1("Bioorganic Greenhouse",
			List.of("Seed Nursery", "Cross-Species Genetics", "Bio-Harvest Hub", "Terra Bloom"),
			true, "Organic soil and planters left behind "
			+ "here make the perfect spot to try growing things here again.",
	List.of(
			"Organic soil and planters left behind make for the perfect spot to grow things here.",
			"Newly-planted seeds have grown into an array of tiny sprouts.",
			"Rare plants grown from the seeds are now cross-bred to create robust species.",
			"The greenhouse is quickly filling up with fruits, vegetables, seeds and legumes.",
			"The Terra Bloom is an expanding oasis for growing food and preserving rare fauna."
			)),
	SPACESHIP_2("Fusion Core Restoration",
			List.of("Plasma Flow Stabiliser", "Core Rebuild", "Stellar Fusion List", "Novacore Powerplant"),
			false, "Fusion cores once abandoned here "
			+ "are salvageable and could still create plenty of energy.",
	List.of(
			"Fusion cores once abandoned here are salvageable and could still create plenty of energy.",
			"The once volatile cores have been stabilised by manipulating their plasma flow.",
			"Work is in progress to rebuild the cores using scavenged materials.",
			"Stellar fusion technology has been harnessed to refuel and restore the fusion cores.",
			"The Novacore Powerplant is now a hub for recycling fusion cores to power endless ships."
			)),
	VOLCANIC_MOON_1("Inferna Prime",
			List.of("Pyrovolt Reactor", "Volcanic Engine", "Sulfur Vent Harvestor", "Molten Grid Array"),
			false, "This moon has the most explosive "
			+ "volcanoes in the galaxy.",
	List.of(
			"This moon has the most explosive volcanoes in the galaxy.",
			"Facilities can now convert the immense heat from the volcanoes into electricity.",
			"Thick smoke and lava are now funnelled into a powerful volcanic engine.",
			"The toxic gases of the volcanoes can now be captured and neutralised for energy production.",
			"A grid of engines stretches across the landscape, harnessing all aspects of volcanic energy."
			)),
	VOLCANIC_MOON_2("Magma Moon",
			List.of("Steam Vent Trap", "Deep Core Tap", "Lava Flow Generator", "Magma Core Matrix"),
			true, "This moon is covered in volcanoes overflowing "
			+ "with slow, steady rivers of lava.",
	List.of(
			"This moon is covered in volcanoes overflowing with slow, steady rivers of lava.",
			"Much of the construction here is now powered by the steam rising off the lava flows.",
			"Drilling operations are releasing the magma deep within the heart of the planet.",
			"The endless lava flows now make for a sustainable and controllable power source.",
			"The Magma Moon has become the very centre of creating energy from lava flows."
			))
	;

	private String name;
	private final List<String> developmentNames;
	private boolean useThe; // determines whether 'the' comes before the name in onLanding()
	private String defaultOnLandingMessage;
	private final List<String> onLandingMessages;
	
	
	/**
	 * Constructor
	 * @param name
	 * @param onLandingMessage
	 */
	private SquareName(String name, List<String> developmentNames, boolean useThe, String defaultOnLandingMessage,
			List<String> onLandingMessages) {
		this.name = name;
		this.developmentNames = developmentNames;
		this.useThe = useThe;
		this.defaultOnLandingMessage = defaultOnLandingMessage;
		this.onLandingMessages = onLandingMessages;
	}
	
	// instance variables
	/**
	 * @return the developmentNames
	 */
	public List<String> getDevelopmentNames() {
		return developmentNames;
	}

	/**
	 * Dynamically retrieves onLandingMessages depending on the current development level.
	 * @param level
	 * @return
	 */
	public String getOnLandingMessageForLevel(int level) {
	    if (onLandingMessages == null || level >= onLandingMessages.size()) {
	        return getDefaultOnLandingMessage(); // fallback - defaults to this
	    }
	    return onLandingMessages.get(level);
	}
	
	/**
	 * Returns the default.
	 * @return
	 */
	public String getDefaultOnLandingMessage() {
		return this.defaultOnLandingMessage;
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

}
