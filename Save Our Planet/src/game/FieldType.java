/**
 * 
 */
package game;

/**
 * 
 */
public enum FieldType {
	
	PLANET("Planet", "🪐", 30, 1.0),
	SPACESHIP("Spaceship", "🛸", 20, 0.5),
	SPACE_STATION("Space Station", "🛰️", 30, 1.0),
	VOLCANIC_MOON("Volcanic Moon", "🌋", 50, 2.0)
	;

	
	// instance variables
	private String name;
	private String fieldEmoji;
	private int carbonDepletionDevelopmentPurchase;
    private double costMultiplier;
    
	
	/**
	 * Constructor
	 * @param name
	 */
	   private FieldType(String name, String fieldEmoji, int carbonDepletionPerDevelopmentPurchase, double costMultiplier) {
	        this.name = name;
	        this.fieldEmoji = fieldEmoji;
	        this.carbonDepletionDevelopmentPurchase = carbonDepletionPerDevelopmentPurchase;
	        this.costMultiplier = costMultiplier;
	   }
	   
	/**
	 * @return the fieldEmoji
	 */
	public String getFieldEmoji() {
		return fieldEmoji;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
     * @return the fixed carbon depletion per development level.
     */
    public int getCarbonDepletionPerLevel() {
        return carbonDepletionDevelopmentPurchase;
    }

    /**
     * @return the cost multiplier for this field type.
     */
    public double getCostMultiplier() {
        return costMultiplier;
    }
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

}
