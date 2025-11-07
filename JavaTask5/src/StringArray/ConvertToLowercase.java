package StringArray;

import java.util.Scanner;

public class ConvertToLowercase {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        String lowerStr = str.toLowerCase();

        System.out.println("Lowercase string: " + lowerStr);

        sc.close();
		
		
	}

}
