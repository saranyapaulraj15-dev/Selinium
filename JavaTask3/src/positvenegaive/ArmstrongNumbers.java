package positvenegaive;

import java.util.Scanner;

public class ArmstrongNumbers {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);

       
        System.out.println("Enter the value of N: ");
        int n = sc.nextInt();

        System.out.println("Armstrong numbers up to " + n + " are:");

        
        for (int num = 1; num <= n; num++) 
        {
            int original = num;
            int sum = 0;
            int digits = 0;

           
            int temp = num;
            while (temp > 0)
            {
                digits++;
                temp /= 10;
            }

           
            temp = num;
            while (temp > 0) 
            {
                int digit = temp % 10;
                sum += Math.pow(digit, digits);
                temp /= 10;
            }

           
            if (sum == original)
            {
                System.out.println(num);
            }
        }

        sc.close();

	}

}
