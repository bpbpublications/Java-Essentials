public class WrapperClassDemo {
    public static void main(String[] args) {

        // Autoboxing
        Integer num = 100;

        // Unboxing
        int value = num;

        // String to Integer
        int number = Integer.parseInt("250");

        // Integer to String
        String str = Integer.toString(500);

        System.out.println("Wrapper Object : " + num);
        System.out.println("Primitive Value: " + value);
        System.out.println("Parsed Integer : " + number);
        System.out.println("String Value   : " + str);
    }
}