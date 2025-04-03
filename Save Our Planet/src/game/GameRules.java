package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 * 
 * The game rules class contains the rules of the game as static strings.
 */
public class GameRules {

    /**
     * General game rules that explain the basic mechanics of the game
     */
    public static final String GENERAL_RULES = 
        "=== General Game Rules ===\n" +
        "1. Each player takes turns rolling 2x 3-sided dice and moving around the board.\n" +
        "2. The goal is to decrease your Carbon Points to 0 while managing your Credits.\n" +
        "3. Paying Credits to buy areas and develop them will decrease your Carbon Points.\n" +
        "4. The game ends when a player reaches 0 Carbon Points first.\n"+
    	"5. If no player reaches 0 Carbon Points, the player with the fewest once the turn limit is reached is the winner.";

    /**
     * Property and development rules that explain how players can buy, own, and develop squares
     * on the board.
     */
    public static final String PROPERTY_RULES =
        "=== Property & Development Rules ===\n" +
        "1. Players can buy unowned squares to become their owner.\n" +
        "2. Players must own all areas in one field before they can begin developing their squares.\n" +
        "3. Owners can develop their squares to begin reducing their Carbon Points.\n" +
        "4. Players must pay a tax when landing on another player's owned square.\n";

    /**
     * Trading rules that explain how players can trade owned squares with each other.
     * 
     */
    public static final String RESELLING_RULES =
        "=== Resell Rules ===\n" +
        "1. Players can sell their owned squares to other players.\n" +
        "2. Selling must be agreed upon by both players.\n" +
        "3. Price of the sale is defined by total development value of the square being sold.\n";

    /**
     * Stealing rules that explain how players can attempt to steal credits from another player
     * when landing on their square.
     */
    public static final String STEALING_RULES =
        "=== Stealing Rules ===\n" +
        "1. Players can attempt to steal Credits from another player when landing on their square.\n" +
        "2. Players will also reduce their Carbon Points and increase their target's Carbon Points."+
        "3. A successful steal requires rolling a dice value of 4 or higher.\n" +
        "4. If the steal fails, the player must pay a penalty of Credits and Carbon Points to the target.\n";
}