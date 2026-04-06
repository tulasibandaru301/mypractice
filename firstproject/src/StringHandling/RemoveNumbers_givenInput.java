package StringHandling;

import java.util.Scanner;

public class RemoveNumbers_givenInput {

	public static void main(String[] args) {
		
     String input = "going2 to3 school4 iam1";
        
        String output = rearrangeSentence(input);
        System.out.println("Output: " + output);
    }

    public static String rearrangeSentence(String str) {
        String[] words = str.split(" ");
        
        // Create an array to hold words in correct order
        String[] result = new String[words.length];
        
        for (String word : words) {
            // Extract number from word
            int position = 0;
            String text = "";
            
            for (char ch : word.toCharArray()) {
                if (Character.isDigit(ch)) {
                    position = ch - '0'; // convert char to int
                } else {
                    text += ch;
                }
            }
            
            // Place word in correct position (index = position - 1)
            result[position - 1] = text;
        }
        
        // Join words into final sentence
        return String.join(" ", result);

    
		
	}

}
