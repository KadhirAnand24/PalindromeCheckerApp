/**
 * =====================================================
 *  MAIN CLASS - UseCase3PalindromeCheckerApp
 * =====================================================
 * <p>
 * Use Case 3: Reverse String Based Palindrome Check
 * <p>
 * Description:
 * This class checks whether a string is a palindrome
 * by reversing the string and comparing it with
 * the original value.
 * <p>
 * At this stage, the application:
 * - Iterates the string in reverse order
 * - Builds a reversed version
 * - Compares original and reversed strings
 * - Displays validation result
 * <p>
 * This introduces transformation-based validation.
 *
 * @author Developer
 * @version 3.0
 */

class UseCase3PalindromeCheckerApp {

    /**
     * Application entry point for UC3.
     *
     */
    static void main() {

        // Original string
        String input = "madam";

        // Variable to store reversed string
        StringBuilder reversed = new StringBuilder();

        // Iterate from the last character to the first
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }

        // Compare original and reversed string
        if (input.contentEquals(reversed)) {
            System.out.println("The string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a Palindrome.");
        }
    }
}
