/**
 * 
 */
package game;

/**
 * 
 */
public class TypewriterEffect {
    public static void printWithDelay(String text, int delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delay); // Pause for 'delay' milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(); // Move to the next line after the text is printed
    }

}