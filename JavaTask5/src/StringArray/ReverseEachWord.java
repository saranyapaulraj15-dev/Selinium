package StringArray;

public class ReverseEachWord {

	public static void main(String[] args) {
		
		String sentence = "S.M.S.M. Hr Sec School";
        String[] words = sentence.split(" ");
        String reversedSentence = "";

        for (String word : words) 
        {
            String reversedWord = "";
            for (int i = word.length() - 1; i >= 0; i--)
            {
                reversedWord += word.charAt(i);
            }
            reversedSentence += reversedWord + " ";
        }

        System.out.println("Original Sentence: " + sentence);
        System.out.println("Reversed Each Word: " + reversedSentence.trim());
    }
		
		
	}


