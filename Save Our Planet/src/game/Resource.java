/**
 * 
 */
package game;

/**
 * During development, AI tools (such as ChatGPT, Deepseek and Copilot) were used to assist with debugging, 
 * understanding java concepts, and finding solutions to specific issues. Please see section 5.4 of our group report
 * for further details.
 */
public abstract class Resource {
	
	// instance variables
    protected int balance;

    
    public Resource(int startingBalance) {
        this.balance = Math.max(0, startingBalance); // Ensures no negative starting balance
    }

    public int getBalance() {
        return balance;
    }

    public void add(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void deduct(int amount) {
        if (amount > 0) {
            balance = Math.max(0, balance - amount); // No negative balances
        }
    }

    public boolean hasEnough(int amount) {
        return balance >= amount;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + balance;
    }
}
