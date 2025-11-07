package SwitchStatement;

import java.util.Scanner;

public class TrafficLightSystem {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter traffic light color (Red, Yellow, Green): ");
        String color = sc.nextLine().toLowerCase(); 

        switch (color) 
        {
            case "red":
                System.out.println("STOP! The light is RED.");
                break;
            case "yellow":
                System.out.println("READY! The light is YELLOW.");
                break;
            case "green":
                System.out.println("GO! The light is GREEN.");
                break;
            default:
                System.out.println("Invalid color! Please enter Red, Yellow, or Green.");
        }

        sc.close();
		
		
	}

}
