/**
 * 
 */
package game;

/**
 * class to hold game rules
 */
public class Rules {
	
	/**
	 * General game rules
	 */
	public void displayGeneralGameRules() {
		
		System.out.println("General Game Rules");
		System.out.println("__________________________________");
		System.out.println("1. Number of players must be minimum 2 and maximum 4");
		System.out.println("2. Players will start with 1500 Sustainium Credits and 500 Carbon Points");
		System.out.println("3. Players will pick up 200 Sustainium Credits every time they pass the Start Square");
		System.out.println("4. Players can use their Sustainium Credits to buy areas, invest in "
				+ "developments or trade areas with other players");
		System.out.println("5. Players can reduce their Carbon Points by investing in developments");
		System.out.println("6. On each turn, player must roll dice to determine landing square");
		System.out.println("7. Player must decide action based on square status");
		System.out.println("8. If a player lands on the Cosmic Void, nothing will happen and they will "
				+"not be able to take any action");
		
		
	}
	
	/**
	 * Rules specific to buying areas, landing on areas and developing areas
	 */
	public void displayPropertyAndDevelopmentRules() {
		
		System.out.println("Property & Development Rules");
		System.out.println("__________________________________");
		System.out.println("1. If player lands on an unowned square they may buy that area using "
				+"Sustainium Credits");
		System.out.println("2. If a player lands on an area owned by another player, the player must pay tax to the owner");
		System.out.println("3. The tax for landing on an owned square increases depending on the development level of that area");
		System.out.println("4. If player does not have enough Sustainium credits to pay tax "
				+"they must pay a toll increasing their carbon points");
		System.out.println("5. Once a player owns all areas in that field they may choose to develop their areas at a cost using "
				+"their Sustainium Credits");
		System.out.println("6. Players must develop their area to 3 levels before being able to "
				+"achieve a Major Development on that area");
		System.out.println("7. If a player lands on an owned area with developments they may choose to invest "
				+ "in those developments paying Sustainium credits to the owner. This will reduce their Carbon Points");
		
	}
	
	/**
	 * Rules regarding trading owned areas amongst players
	 */
	public void displayAreaResaleRules() {
		
		System.out.println("Area Resale Rules");
		System.out.println("__________________________________");
		System.out.println("1. On each turn, a player may sell an area they own for the original cost to buy or "
				+"if developed, for the equivalent of the current development level cost");
		System.out.println("2. If a player owns all areas in that field but chooses to sell a single area "
				+"all development in that field will halt until a player owns all areas once again");
			
			
		}

	/**
	 * Rules for attempting to steal resources from another player
	 */
	public void displayStealingRules() {
		
		System.out.println("Stealing Rules");
		System.out.println("__________________________________");
		System.out.println("1. If a player lands on an area owned by another player they "
				+ "may attempt to steal credits from the owner by rolling the dice");
		System.out.println("2. If the stealer rolls an 8 or higher the steal is successful and they "
				+"will receive 100 Sustainium Credits from the owner");
		System.out.println("3. If the stealer rolls a 7 or lower the steal is unsuccessful and "
				+"and they will have to pay a penalty of 50 credits to the owner and will "
				+"also incur Carbon Points from the owner");
		
		
	}

}
