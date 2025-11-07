package SwitchStatement;

import java.util.Scanner;

public class GradePointAverage {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a letter grade (A, B, C, D, F): ");
        char grade = sc.next().toUpperCase().charAt(0); 
        double gradePoint;

        switch (grade)
        {
            case 'A':
                gradePoint = 4.0;
                System.out.println("Grade Point: " + gradePoint);
                break;
            case 'B':
                gradePoint = 3.0;
                System.out.println("Grade Point: " + gradePoint);
                break;
            case 'C':
                gradePoint = 2.0;
                System.out.println("Grade Point: " + gradePoint);
                break;
            case 'D':
                gradePoint = 1.0;
                System.out.println("Grade Point: " + gradePoint);
                break;
            case 'F':
                gradePoint = 0.0;
                System.out.println("Grade Point: " + gradePoint);
                break;
            default:
                System.out.println("Invalid grade! Please enter A, B, C, D, or F.");
        }

        sc.close();
		
	}

}
