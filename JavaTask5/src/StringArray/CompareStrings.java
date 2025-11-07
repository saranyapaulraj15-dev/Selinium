package StringArray;

import java.util.Scanner;

public class CompareStrings {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first string: ");
        String str1 = sc.nextLine();

        System.out.println("Enter the second string: ");
        String str2 = sc.nextLine();

        if (str1.equals(str2))
        {
            System.out.println("The two strings are equal.");
        } 
        else 
        {
            System.out.println("The two strings are not equal.");
        }

        sc.close();

	}

}
