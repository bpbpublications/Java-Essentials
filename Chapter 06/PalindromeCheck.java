public class PalindromeCheck {
    public static void main(String[] args) {
        String original = "madam";
        String reversed = "";

        // Building the reversed string manually using charAt()
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        // Comparing using equals()
        if (original.equals(reversed)) {
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is not a palindrome.");
        }
    }
} 