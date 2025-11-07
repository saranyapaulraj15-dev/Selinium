package StringArray;

import java.util.Scanner;

public class ReplaceCharacters {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a string: ");
	        String str = sc.nextLine();

	        System.out.println("Enter the character to replace: ");
	        char oldChar = sc.next().charAt(0);

	        System.out.print("Enter the new character: ");
	        char newChar = sc.next().charAt(0);

	        String replacedStr = str.replace(oldChar, newChar);

	        System.out.println("Updated string: " + replacedStr);

	        sc.close();
		
	}

}
