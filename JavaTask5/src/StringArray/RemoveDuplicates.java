package StringArray;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		
		String str = "banana";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

           
            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("String after removing duplicates: " + result);
		
	}

}
