package SwitchStatement;

import java.util.Scanner;

public class DayToActivityPlanner {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter day number (1 for Monday, 2 for Tuesday, ..., 7 for Sunday): ");
        int day = sc.nextInt();

        switch (day)
        {
            case 1:
                System.out.println("Monday: Focus on work or study goals.");
                break;
            case 2:
                System.out.println("Tuesday: Go for a workout or jog.");
                break;
            case 3:
                System.out.println("Wednesday: Midweek relaxation or movie night.");
                break;
            case 4:
                System.out.println("Thursday: Plan for the weekend or catch up on reading.");
                break;
            case 5:
                System.out.println("Friday: Enjoy time with friends or family.");
                break;
            case 6:
                System.out.println("Saturday: Go shopping or enjoy a hobby.");
                break;
            case 7:
                System.out.println("Sunday: Rest and prepare for the upcoming week.");
                break;
            default:
                System.out.println("Invalid input! Please enter a number between 1 and 7.");
        }

        sc.close();
		
	}

}
