/**
 * 
 */
package game;

/**
 * 
 */
public enum FieldType {
	
	PLANET("Planet"),
	SPACESHIP("Spaceship"),
	SPACE_STATION("Space Station"),
	VOLCANIC_MOON("Volcanic Moon")
	;

	
	// instance variables
	private String name;
	
	
	/**
	 * Constructor
	 * @param name
	 */
	private FieldType(String name) {
		this.name = name;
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

}
