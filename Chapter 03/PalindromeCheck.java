public class PalindromeCheck {
    public static void main(String[] args) {
        int num = 12121, reversed = 0, temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }
        if (num == reversed) {
            System.out.println(num + " is a palindrome.");
        } else {
            System.out.println(num + " is not a palindrome.");
        }
    }
}  