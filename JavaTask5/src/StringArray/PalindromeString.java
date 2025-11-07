package StringArray;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        
	        str = str.toLowerCase();

	        int length = str.length();
	        boolean isPalindrome = true;

	       
	        for (int i = 0; i < length / 2; i++) 
	        {
	            if (str.charAt(i) != str.charAt(length - i - 1))
	            {
	                isPalindrome = false;
	                break;
	            }
	        }

	        if (isPalindrome)
	            System.out.println("The string is a palindrome.");
	        else
	            System.out.println("The string is NOT a palindrome.");

	        sc.close();
		
	}

}
