package positvenegaive;

import java.util.Scanner;

public class LCMofTwoNumbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.println("Enter second number: ");
        int num2 = sc.nextInt();

        int lcm = 0;

        
        int max = (num1 > num2) ? num1 : num2;

       
        for (int i = max; ; i++) 
        { 
            if (i % num1 == 0 && i % num2 == 0)
            {
                lcm = i;
                break; 
            }
        }

       
        System.out.println("The LCM of " + num1 + " and " + num2 + " is: " + lcm);

        sc.close();

	}

}
