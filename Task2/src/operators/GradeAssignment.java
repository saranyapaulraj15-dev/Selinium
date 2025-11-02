package operators;

import java.util.Scanner;

public class GradeAssignment {

	public static void main(String[] args) {
	
		Scanner sc= new Scanner(System.in);
		
		 System.out.println("Enter your score (0 - 100): ");
	        int score = sc.nextInt();

	        
	        String grade = (score>100)?"Invalid"
	        		     :(score >= 90) ? "A"
	                     : (score >= 70) ? "B"
	                     : (score >= 50) ? "C"
	                     : (score >= 35) ? "D"
	                     : "F";

	        System.out.println("Your grade is: " + grade);

	        sc.close();
		 
		 

	}

}
