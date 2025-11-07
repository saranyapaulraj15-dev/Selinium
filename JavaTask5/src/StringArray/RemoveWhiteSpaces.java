package StringArray;

import java.util.Scanner;

public class RemoveWhiteSpaces {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        
        String noSpaces = str.replaceAll("\\s+", "");

        System.out.println("String without white spaces: " + noSpaces);

        sc.close();
		
		
	}

}
