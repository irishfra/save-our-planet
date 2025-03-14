/**
 * 
 */
package game;

import java.util.Map;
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
	public VolcanicMoon(SquareName name, Player owner, boolean isOwned, int costToBuy, int developmentLevel) {
		super(name, owner, isOwned, costToBuy, developmentLevel);
	}

	@Override
	public void onLanding(Player player, GameBoard board) {
		
		Scanner scanner = new Scanner(System.in);
		
		Square square = Board.getSquare(position);//where is position defined? 
		
		int playerChoice=0;
		
		 if (!isOwned()) {
			 
			 //need to create player class
	            System.out.println(player.getName() + " can buy " 
	            				+ this.getName() + " for " + this.getCostToBuy() + " credits.");
	            System.out.println("Would you like to buy " + this.getName() + "?");
	            System.out.println("1. Yes");
	            System.out.println("2. No");
	            
	            playerChoice = scanner.nextInt();
				 
				 switch (playerChoice) {
				 case 1:
					 int amount = (int) (this.getCostToBuy());
					 Actions.buyArea(square, amount);
					 break;
				 case 2: 
					 continue;
					 break;
				default:
					System.out.println("Invalid choice");
					 
				 }
	            
	        } else if (isOwned() && this.getDevelopmentLevel()==0) {
	        	
	        	System.out.println("Volcanic Moon " + this.getName() 
	        					+ "is owned by " + this.getOwner());
	            System.out.println(player.getName() + " must pay landing tax to " + this.getOwner() + ". Landing tax = " 
	        					+ (this.getCostToBuy()*this.LANDING_COST_MULTIPLIER) + " credits."); 
	            
	            Actions.payTax(player, this.getCostToBuy()*this.LANDING_COST_MULTIPLIER);
	           
	            	
	            
	        } else if (isOwned() && this.getDevelopmentLevel()>=1) {
	        	
	        	System.out.println("Volcanic Moon " + this.getName() 
								+ "is owned by " + this.getOwner());
				System.out.println(player.getName() + " must either: ");
				
				System.out.println("1. Pay landing tax to " + this.getOwner() + ". Landing tax = " 
								+ (this.getCostToBuy()*this.LANDING_COST_MULTIPLIER) + " credits."); 
				System.out.println("2. Invest in Volcanic Moon " + this.getName() + "'s development. "
						+ "Development level is " + this.getDevelopmentLevel() + "Investment cost = " 
								+ (this.getDevelopmentCost()) + " credits.");
				System.out.println("3. Attempt a resource steal!"
								+ "You must roll an 8 or higher to receive 'X' credits from " + this.getOwner()
								+ ". If you roll a 7 or lower you will pay 'X' credits to " + this.getOwner()
								+ ". You will also incur a fine for Wreckless Resource Siphoning of 'X' credits."
								+ "Choose wisely...");
	        	
				 playerChoice = scanner.nextInt();
				 
				 switch (playerChoice) {
				 case 1:
					 Actions.payTax(player, this.getCostToBuy()*this.LANDING_COST_MULTIPLIER);
					 break;
				 case 2: 
					 Actions.investInDevelopment(square, this.getDevelopmentCost());
					 break;
				 case 3:
					 Actions.attemptSteal(this.getOwner());
					 break;
				default:
					System.out.println("Invalid choice");
					 
				 }
	        }
		 
			

	}

	@Override
	public Map<Integer, String> getDevelopmentNames() {
		// TODO Auto-generated method stub
		return null;
	}

	

}
