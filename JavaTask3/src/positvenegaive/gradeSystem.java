package positvenegaive;

import java.util.Scanner;

public class gradeSystem {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		

        System.out.println("Enter your score (0 - 100): ");
        int score1 = sc.nextInt();

        char grade;

        
        if (score1 >= 90) {
            grade = 'A';
        } else if (score1 >= 80) {
            grade = 'B';
        } else if (score1 >= 70) {
            grade = 'C';
        } else if (score1 >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        
        System.out.println("Your grade is: " + grade);

        sc.close();
	}

}
