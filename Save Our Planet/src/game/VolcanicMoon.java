/**
 * 
 */
package game;

import java.util.Scanner;

/**
 * 
 */
public class VolcanicMoon extends DevelopableSquare {

	/**
	 * @param name
	 * @param owner
	 * @param isOwned
	 * @param costToBuy
	 * @param developmentLevel
	 * @param developmentLevelCost
	 */
	public VolcanicMoon(SquareName name, Player owner, boolean isOwned, int costToBuy, int developmentLevel,
			int developmentLevelCost) {
		super(name, owner, isOwned, costToBuy, developmentLevel, developmentLevelCost);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void onLanding(Player player) {
		
Scanner scanner = new Scanner(System.in);
		
		int playerChoice=0;
		
		  if (!isOwned()) {
			 
	            System.out.println(player.getName() + " can buy " 
	            				+ name + " for " + costToBuy + " credits.");
	            
	        } else if (isOwned() && this.getDevelopmentLevel()==0) {
	        	
	        	System.out.println("Space Station " + this.getName() 
	        					+ "is owned by " + this.owner.getName());
	            System.out.println(player.getName() + " must pay landing tax to " + owner.getName() + ". Landing tax = " 
	        					+ (this.getCostToBuy()/2) + " credits."); 
	           
	            	
	            
	        } else if (isOwned() && this.getDevelopmentLevel()>=1) {
	        	
	        	System.out.println("Space Station " + this.getName() 
								+ "is owned by " + this.owner.getName());
				System.out.println(player.getName() + " must either: ");
				
				System.out.println("1. Pay landing tax to " + this.owner.getName() + ". Landing tax = " 
								+ (this.getCostToBuy()/2) + " credits."); 
				System.out.println("2. Invest in Planet " + this.getName() + "'s development. Investment cost = " 
								+ (this.getDevelopmentLevelCost()/2) + " credits.");
				System.out.println("3. Attempt a resource steal!"
								+ "You must roll an 8 or higher to receive 'X' credits from " + this.owner.getName()
								+ ". If you roll a 7 or lower you will pay 'X' credits to " + this.owner.getName()
								+ ". You will also incur a fine for Wreckless Resource Siphoning of 'X' credits."
								+ "Choose wisely...");
	        	
	        }
		  
			  playerChoice = scanner.nextInt();
				 
				 switch (playerChoice) {
				 case 1:
					 Actions.payTax();
					 break;
				 case 2: 
					 Actions.investInDevelopment();
					 break;
				 case 3:
					 Actions.attemptSteal();
					 break;
				default:
					System.out.println("Invalid choice");
					 
				 }

		
	}

	

}
