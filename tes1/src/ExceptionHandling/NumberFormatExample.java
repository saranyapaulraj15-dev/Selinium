package ExceptionHandling;

public class NumberFormatExample {

	public static void main(String[] args) {
		
		  String strNumber = "saranya"; 
	        try 
	        {
	            
	            int number = Integer.parseInt(strNumber);
	            System.out.println("Converted number: " + number);
	        } 
	        catch (NumberFormatException e)
	        {
	            System.out.println("Error: The string cannot be converted to a number!"+e);
	        }

	        System.out.println("Program continues normally after handling the exception.");
		
	}

}
