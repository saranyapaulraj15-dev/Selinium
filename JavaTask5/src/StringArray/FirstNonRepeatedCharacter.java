package StringArray;

import java.util.Scanner;

public class FirstNonRepeatedCharacter {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        
        str = str.toLowerCase();

        boolean found = false;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            
            if (ch == ' ')
                continue;

            
            if (str.indexOf(ch) == str.lastIndexOf(ch)) 
            {
                System.out.println("The first non-repeated character is: " + ch);
                found = true;
                break;
            }
        }

        if (!found)
        {
            System.out.println("No non-repeated character found.");
        }

        sc.close();

	}

}
