package game;

/**
 * The game rules class contains the rules of the game as static strings.
 * 
 * 
 * @author 
 */
public class GameRules {

    /**
     * General game rules that explain the basic mechanics of the game
     */
    public static final String GENERAL_RULES = 
        "=== General Game Rules ===\n" +
        "1. Each player takes turns rolling the dice and moving around the board.\n" +
        "2. Players earn credits and carbon points based on the squares they land on.\n" +
        "3. The goal is to accumulate the most carbon points while managing your credits.\n" +
        "4. The game ends after a set number of turns, and the player with the highest carbon points wins.\n";

    /**
     * Property and development rules that explain how players can buy, own, and develop squares
     * on the board.
     */
    public static final String PROPERTY_RULES =
        "=== Property & Development Rules ===\n" +
        "1. Players can buy unowned squares to become their owner.\n" +
        "2. Owners can develop their squares to increase their value.\n" +
        "3. Players must pay rent when landing on another player's developed square.\n";

    /**
     * Trading rules that explain how players can trade owned squares with each other.
     * 
     */
    public static final String TRADING_RULES =
        "=== Trading Rules ===\n" +
        "1. Players can trade owned squares with each other.\n" +
        "2. Trades must be agreed upon by both players.\n" +
        "3. Trades can include credits or carbon points as part of the deal.\n";

    /**
     * Stealing rules that explain how players can attempt to steal credits from another player
     * when landing on their square.
     */
    public static final String STEALING_RULES =
        "=== Stealing Rules ===\n" +
        "1. Players can attempt to steal credits from another player when landing on their square.\n" +
        "2. A successful steal requires rolling a dice value of 8 or higher.\n" +
        "3. If the steal fails, the player must pay a penalty.\n";
}