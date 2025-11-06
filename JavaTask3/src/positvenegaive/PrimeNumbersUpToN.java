package positvenegaive;

import java.util.Scanner;

public class PrimeNumbersUpToN {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter a number (N): ");
        int n = sc.nextInt();

        System.out.println("Prime numbers up to " + n + " are:");

        
        for (int i = 2; i <= n; i++) 
        {
            boolean isPrime = true;

           
            for (int j = 2; j < i; j++) 
            {
                if (i % j == 0) 
                {
                    isPrime = false; 
                    break;                 }
            }

           
            if (isPrime)
            {
                System.out.print(i + " ");
            }
        }

        sc.close();

	}

}
