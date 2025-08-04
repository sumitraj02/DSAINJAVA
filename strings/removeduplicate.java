import java.util.*;

// Removing duplicate characters from a string, print in lexicographical order
class removeduplicate {
    public static String removeDuplicateLetters(String s) {
        Set<Character> uniqueChars = new TreeSet<>();
        for (char c : s.toCharArray()) {
            uniqueChars.add(c);
        }
        StringBuilder result = new StringBuilder();
        for (char c : uniqueChars) {
            result.append(c);
        }
        return result.toString();
    }

    public static void main(String[] args) {
       // Scanner sc = new Scanner(System.in);
        System.out.println("Enter the input string");
        // String s = sc.nextLine();
        String s = "cbacdcbc";
        String res = removeDuplicateLetters(s);
        System.out.println("new string is: " + res);
    }
}
