/**
 * 
 */
package game;

import java.util.HashMap;
import java.util.Map;

/**
 * 
 */
public abstract class DevelopableSquare extends OwnableSquare {
	
	// constants
	private static final int BASE_DEVELOPMENT_LEVEL = 0;
	private static final int MAXIMUM_DEVELOPMENT_LEVEL = 4; // saves another variable
	
	// instance variables
	private int developmentLevel;
	private int developmentLevelCost;
	
	 // Development details
    private static final Map<String, String[]> DEVELOPMENT_NAMES = new HashMap<>();
    private static final Map<String, Double[]> DEVELOPMENT_COST_MULTIPLIERS = new HashMap<>();
    
    static {
        // Planet Field
        DEVELOPMENT_NAMES.put("p1", new String[]{"Wind Turbine 1", "Wind Turbine 2", "Wind Turbine 3", "Cyclone Core Plant"});
        DEVELOPMENT_NAMES.put("p2", new String[]{"Lithium 1", "Lithium 2", "Lithium 3", "Eco Core Extraction"});
        DEVELOPMENT_NAMES.put("p3", new String[]{"Water Mill 1", "Water Mill 2", "Water Mill 3", "Ocean Force Generator"});
        
        DEVELOPMENT_COST_MULTIPLIERS.put("p1", new Double[]{1.5, 2.0, 2.5, 4.0});
        DEVELOPMENT_COST_MULTIPLIERS.put("p2", new Double[]{1.5, 2.0, 2.5, 4.0});
        DEVELOPMENT_COST_MULTIPLIERS.put("p3", new Double[]{1.5, 2.0, 2.5, 4.0});
        
        // Space Station Field
        DEVELOPMENT_NAMES.put("sSt1", new String[]{"Green Nano-Tech Lab", "AI Climate Control Centre", "Quantum Resource Synthesizer", "Advanced Research Facility"});
        DEVELOPMENT_NAMES.put("sSt2", new String[]{"Solar Panels", "Energy Storage Banks", "Solar Flare Management System", "Solar Mega-Harvester"});
        DEVELOPMENT_NAMES.put("sSt3", new String[]{"Hydroponic Farms", "Atmospheric Recycling Unit", "Zero-Waste Processing Lab", "Eco-Habitat Expansion"});

        DEVELOPMENT_COST_MULTIPLIERS.put("sSt1", new Double[]{1.5, 2.0, 2.5, 4.0});
        DEVELOPMENT_COST_MULTIPLIERS.put("sSt2", new Double[]{1.5, 2.0, 2.5, 4.0});
        DEVELOPMENT_COST_MULTIPLIERS.put("sSt3", new Double[]{1.5, 2.0, 2.5, 4.0});

        // Spaceship Field
        DEVELOPMENT_NAMES.put("sSh1", new String[]{"Seed Nursery", "Cross-Species Genetics", "Bio Harvest Hub", "Terra Bloom"});
        DEVELOPMENT_NAMES.put("sSh2", new String[]{"Plasma Flow Stabilizer", "Core Rebuild", "Stellar Fusion Test", "Novacore Powerplant"});

        DEVELOPMENT_COST_MULTIPLIERS.put("sSh1", new Double[]{1.5, 2.0, 2.5, 4.0});
        DEVELOPMENT_COST_MULTIPLIERS.put("sSh2", new Double[]{1.5, 2.0, 2.5, 4.0});

        // Volcanic Moon Field
        DEVELOPMENT_NAMES.put("vM1", new String[]{"Pyrovolt Reactor", "Volcanic Engine", "Sulphur Vent Harvester", "Molten Grid Array"});
        DEVELOPMENT_NAMES.put("vM2", new String[]{"Steam Vent Tap", "Deep Core Tap", "Lava Flow Generator", "Magma Core Matrix"});

        DEVELOPMENT_COST_MULTIPLIERS.put("vM1", new Double[]{1.5, 2.0, 2.5, 4.0});
        DEVELOPMENT_COST_MULTIPLIERS.put("vM2", new Double[]{1.5, 2.0, 2.5, 4.0});
    }
	
	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 */
	public DevelopableSquare(SquareName name, Player owner, boolean isOwned,
			String field, String area,int costToBuy, int developmentLevel, int developmentLevelCost) {
		super(name, owner, isOwned, field, area);
		this.field = field;
        this.area = area;
		this.costToBuy = costToBuy;
		this.developmentLevel = BASE_DEVELOPMENT_LEVEL; // default to start with
		this.developmentLevelCost = developmentLevelCost;
	}
	
	 // Get the current development name
    public String getCurrentDevelopmentName() {
        if (developmentLevel == 0) return "Undeveloped";
        return DEVELOPMENT_NAMES.get(area)[developmentLevel - 1];
    }

    // Get the cost for the next development stage
    public int getDevelopmentCost() {
        if (developmentLevel >= 4) return -1; // No further development
        return (int) (costToBuy * DEVELOPMENT_COST_MULTIPLIERS.get(area)[developmentLevel]);
    }
	
	/**
	 * @return the developmentLevel
	 */
	public int getDevelopmentLevel() {
		return developmentLevel;
	}

	/**
	 * @param developmentLevel the developmentLevel to set
	 */
	public void setDevelopmentLevel(int developmentLevel) {
		this.developmentLevel = developmentLevel;
	}
	
	/**
	 * @return the developmentLevelCost
	 */
	public int getDevelopmentLevelCost() {
		if (developmentLevel >= MAXIMUM_DEVELOPMENT_LEVEL) return -1; // No further development
	    if (!DEVELOPMENT_COST_MULTIPLIERS.containsKey(area)) return 0; // Invalid area
	    
	    return (int) (costToBuy * DEVELOPMENT_COST_MULTIPLIERS.get(area)[developmentLevel]);
	}
	
//	/**CALCULATED DYNAMICALLY
//	 * @param developmentLevelCost the developmentLevelCost to set
//	 */
//	public void setDevelopmentLevelCost(int developmentLevelCost) {
//		this.developmentLevelCost = developmentLevelCost;
//	}
	
	// still abstract
	public abstract void onLanding(Player player);

}
