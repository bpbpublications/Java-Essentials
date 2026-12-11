public class MultipleCatch
{
    public static void main(String[] args)
    {
        try
        {
            int arr[] = new int[5];
            arr[10] = 100;          // Generates ArrayIndexOutOfBoundsException

            int result = 10 / 0;    // Generates ArithmeticException
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index is out of bounds.");
        }
        catch(ArithmeticException e)
        {
            System.out.println("Division by zero is not allowed.");
        }
        catch(Exception e)
        {
            System.out.println("Some other exception occurred.");
        }
    }
}