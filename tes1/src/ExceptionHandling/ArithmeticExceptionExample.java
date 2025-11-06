package ExceptionHandling;

public class ArithmeticExceptionExample {

	public static void main(String[] args) {
		
		int a = 10;
        int b = 0; 

        try {
           
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) 
        {
            
            System.out.println("Error: Division by zero is not allowed!"+e);
        }
       finally {
	

        System.out.println("Program continues normally after exception handling.");
    }
	}
		
	}


