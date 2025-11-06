package ExceptionHandling;

public class StringIndexOutOfBoundsExample {

	public static void main(String[] args) {
		
		String text = "Hello";

        try {
                    
        	char ch = text.charAt(7);
            System.out.println("Character at index 10: " + ch);
        } 
        catch (StringIndexOutOfBoundsException e)
        {
            System.out.println("Error: Index out of range! Valid range is 0 to " + e);
        }

        System.out.println("Program continues normally after handling the exception.");


	}

}
