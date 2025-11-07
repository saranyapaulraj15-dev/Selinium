package StringArray;

import java.util.Scanner;

public class ConcatenateStrings {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter the first string: ");
	        String str1 = sc.nextLine();

	        System.out.println("Enter the second string: ");
	        String str2 = sc.nextLine();

	        String result = str1 + str2; 
	        System.out.println("Concatenated string: " + result);

	        sc.close();
		
	}

}
