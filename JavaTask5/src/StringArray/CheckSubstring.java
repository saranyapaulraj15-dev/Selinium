package StringArray;

import java.util.Scanner;

public class CheckSubstring {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter the main string: ");
        String mainStr = sc.nextLine();

        System.out.print("Enter the substring to check: ");
        String subStr = sc.nextLine();

        if (mainStr.contains(subStr))
        {
            System.out.println("The substring \"" + subStr + "\" is present in the main string.");
        } 
        else
        {
            System.out.println("The substring \"" + subStr + "\" is NOT present in the main string.");
        }

        sc.close();
		
		
	}

}
