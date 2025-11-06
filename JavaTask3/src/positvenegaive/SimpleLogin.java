package positvenegaive;

import java.util.Scanner;

public class SimpleLogin {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        
        String correctUsername = "saranya";
        String correctPassword = "saru@321";

       
        System.out.println("Enter username: ");
        String username = sc.nextLine();

        System.out.println("Enter password: ");
        String password = sc.nextLine();

        
        if (username.equals(correctUsername) && password.equals(correctPassword)) 
        {
            System.out.println("Login successful! Welcome, " + username + ".");
        } 
        else if (!username.equals(correctUsername) && !password.equals(correctPassword)) 
        {
            System.out.println("Invalid username and password!");
        }
        else if (!username.equals(correctUsername))
        {
            System.out.println("Invalid username!");
        } else
        {
            System.out.println("Invalid password!");
        }

        sc.close();
		
	}

}
