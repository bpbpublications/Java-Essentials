public class VowelCounter {
    public static void main(String[] args) {
        String input = "Java Programming";
        int count = 0;
        input = input.toLowerCase();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if ("aeiou".contains(String.valueOf(ch))) {
                count++;
            }
        }

        System.out.println("Number of vowels: " + count);
    }
}