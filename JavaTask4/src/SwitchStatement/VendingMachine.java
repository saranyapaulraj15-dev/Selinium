package SwitchStatement;

import java.util.Scanner;

public class VendingMachine {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        System.out.println("=== Simple Vending Machine ===");
	        System.out.println("1. Chips");
	        System.out.println("2. Soda");
	        System.out.println("3. Candy");
	        System.out.print("Enter your choice (1-3): ");
	        int choice = sc.nextInt();

	        switch (choice) 
	        {
	            case 1:
	                System.out.println("You selected: Chips");
	                break;
	            case 2:
	                System.out.println("You selected: Soda");
	                break;
	            case 3:
	                System.out.println("You selected: Candy");
	                break;
	            default:
	                System.out.println("Invalid choice! Please select a number between 1 and 3.");
	        }

	        sc.close();
		
	}

}
