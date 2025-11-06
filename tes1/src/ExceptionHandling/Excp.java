package ExceptionHandling;

public class Excp {

	public static void main(String[] args) {
		
		try
		{
			
            int a = 10;
            int b = 0;
            int result = a / b; 
            System.out.println("Result: " + result);
			
			
        } catch (Exception e)
		{
            System.out.println("Error: Cannot divide by zero"+e);
        }

		finally
		{
			System.out.println("---");
		}
		
	}

}
