package operators;

import java.util.Scanner;

public class LeapYearCheck {

	public static void main(String[] args) {
		
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter a year: ");
        int year = sc.nextInt();

        
        String result = (year % 4 == 0) 
                        ? ((year % 100 == 0) 
                            ? ((year % 400 == 0) ? "Leap Year" : "Not a Leap Year") 
                            : "Leap Year") 
                        : "Not a Leap Year";

        System.out.println(year + " is " + result);

        sc.close();
	}

}
