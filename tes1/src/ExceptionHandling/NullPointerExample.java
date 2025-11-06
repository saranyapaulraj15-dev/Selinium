package ExceptionHandling;

public class NullPointerExample {

	public static void main(String[] args) {
		
		 String str = null; 
	        try {
	           
	            System.out.println(str.length());
	        } 
	        catch (NullPointerException e)
	        {
	            System.out.println("Error: You are trying to access a method on a null object!"+e);
	        }
	        finally 
	        {
	        	System.out.println("Program continues normally after handling the exception.");
	        	
	        }
	        
		
		
	}

}
