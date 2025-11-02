package positvenegaive;

import java.util.Scanner;

public class vowels {

	public static void main(String[] args) {
		
		
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a single alphabet: ");
	        char ch = sc.next().charAt(0); 

	        
	        ch = Character.toLowerCase(ch);

	        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	        
	        	System.out.println(ch + " is a vowel.");
	        } 
	        else if ((ch >= 'a' && ch <= 'z')) {
	           
	        	System.out.println(ch + " is a consonant.");
	        }
	        else {
	            System.out.println("Invalid input! Please enter an alphabet.");
	        }

	        sc.close();
	}

}
