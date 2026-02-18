class UseCase4PalindromeCheckerApp {

    /**
     * Application entry point.
     */
    static void main() {

        // Hardcoded input string
        String input = "madam";

        // Convert string to character array
        char[] characters = input.toCharArray();

        // Two-pointer approach
        int left = 0;
        int right = characters.length - 1;

        boolean isPalindrome = true;

        while (left < right) {
            if (characters[left] != characters[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        // Display result
        System.out.println("Input String: " + input);

        if (isPalindrome) {
            System.out.println("Result: The string is a palindrome.");
        } else {
            System.out.println("Result: The string is NOT a palindrome.");
        }
    }
}
