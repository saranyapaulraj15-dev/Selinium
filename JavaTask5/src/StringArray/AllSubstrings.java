package StringArray;

public class AllSubstrings {

	public static void main(String[] args) {
	
		
		String str = "SARAN";

        System.out.println("All substrings of the string \"" + str + "\":");

        
        for (int i = 0; i < str.length(); i++) 
        {
            
            for (int j = i + 1; j <= str.length(); j++)
            {
                
                System.out.println(str.substring(i, j));
            }
        }

	}

}
