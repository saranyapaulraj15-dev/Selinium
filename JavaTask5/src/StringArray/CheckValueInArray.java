package StringArray;

import java.util.Scanner;

public class CheckValueInArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) 
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the value to search for: ");
        int value = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) 
        {
            if (arr[i] == value)
            {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("The value " + value + " is present in the array.");
        else
            System.out.println("The value " + value + " is NOT present in the array.");

        sc.close();


	}

}
