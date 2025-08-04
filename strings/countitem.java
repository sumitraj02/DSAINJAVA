import java.util.*;

//program to count the number of consonant,vowels,//digits and special characters in a string
//and also to count the number of words in a string
public class countitem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        int vowels = 0, consonants = 0, digits = 0, special, words = 0;
        System.out.println("Enter a string:");
        str= sc.nextLine();
        special = str.length() - (str.replaceAll("[^a-zA-Z0-9]", "").length());        
        for (int i = 0; i < str.length(); i++) {    
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                if ("aeiouAEIOU".indexOf(ch) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (!Character.isWhitespace(ch)) {
                special++;
            }
        }
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
        System.out.println("Number of digits: " + digits);
        System.out.println("Number of special characters: " + special);
        words = str.split("\\s+").length; // Count words by splitting on whitespace
        System.out.println("Number of words: " + words);
        sc.close();
    }
}
