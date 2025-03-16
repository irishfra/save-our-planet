/**
 * 
 */
package game;

import java.util.Map;
import java.util.Scanner;

/**
 * 
 */
public class SpaceStation extends DevelopableSquare {

	// constants
	private static final int COST_TO_BUY_MULTIPLIER = 1;
	private static final int SPACE_STATION_COST = BASE_COST_TO_BUY * COST_TO_BUY_MULTIPLIER;


	/**
	 * 
	 * @param name
	 */
	public SpaceStation(SquareName name) {
		super(name, SPACE_STATION_COST);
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
					 Player.buyArea(square, amount);
					 break;
				 case 2: 
					 continue;
					 break;
				default:
					System.out.println("Invalid choice");
					 
				 }
	            
	        } else if (isOwned() && this.getDevelopmentLevel()==0) {
	        	
	        	System.out.println("Space Station " + this.getName() 
	        					+ "is owned by " + this.getOwner());
	            System.out.println(player.getName() + " must pay landing tax to " + this.getOwner() + ". Landing tax = " 
	        					+ (this.getCostToBuy()*this.LANDING_COST_MULTIPLIER) + " credits."); 
	            
	            Player.payTax(player, this.getCostToBuy()*this.LANDING_COST_MULTIPLIER);
	           
	            	
	            
	        } else if (isOwned() && this.getDevelopmentLevel()>=1) {
	        	
	        	System.out.println("Space Station " + this.getName() 
								+ "is owned by " + this.getOwner());
				System.out.println(player.getName() + " must either: ");
				
				System.out.println("1. Pay landing tax to " + this.getOwner() + ". Landing tax = " 
								+ (this.getCostToBuy()*this.LANDING_COST_MULTIPLIER) + " credits."); 
				System.out.println("2. Invest in Space Station " + this.getName() + "'s development. "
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
					 Player.payTax(player, this.getCostToBuy()*this.LANDING_COST_MULTIPLIER);
					 break;
				 case 2: 
					 Player.investInDevelopment(square, this.getDevelopmentCost());
					 break;
				 case 3:
					 Player.attemptSteal(this.getOwner());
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
	
    @Override
    public FieldType getFieldType() {
        return FieldType.SPACE_STATION;
    }

}
