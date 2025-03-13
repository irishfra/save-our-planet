/**
 * 
 */
package game;

/**
 * 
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

