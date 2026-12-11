public class NestedTry
{
    public static void main(String[] args)
    {
        try
        {
            int arr[] = {10, 20, 30};

            try
            {
                System.out.println(arr[5]);
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println("Array index is out of bounds.");
            }

            int result = 10 / 0;
        }
        catch(ArithmeticException e)
        {
            System.out.println("Division by zero is not allowed.");
        }
    }
}