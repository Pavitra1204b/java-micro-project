6. Java Program
//Source file: Main.java
// String Toolkit using StringBuffer
public class Main {
    public static void main(String[] args) {
        String text = "java programming is fun";
 
        System.out.println("Original    : " + text);
        System.out.println("Reversed    : " + StringToolkit.reverse(text));
        System.out.println("Capitalized : " + StringToolkit.capitalize(text));
        System.out.println("Vowels      : " + StringToolkit.countVowels(text));
        System.out.println("Words       : " + StringToolkit.countWords(text));
        System.out.println("Unique chars: " + StringToolkit.removeDuplicates(text));
        System.out.println("Replaced    : "
                + StringToolkit.replaceAll(text, "fun", "powerful"));
        System.out.println("Palindrome  : " + StringToolkit.isPalindrome(text));
        System.out.println("\"Madam\" palindrome: "
                + StringToolkit.isPalindrome("Madam"));
        System.out.println("Toggle case : " + StringToolkit.toggleCase("Java"));
        System.out.println("Inserted    : "
                + StringToolkit.insertAt("Java fun", 5, "is "));
        System.out.println("Deleted     : "
                + StringToolkit.deleteRange("Java is fun", 4, 7));
        System.out.println("Count of 'a': "
                + StringToolkit.countChar(text, 'a'));
    }
}
 
class StringToolkit {
    // Reverse the characters
    static String reverse(String s) {
        return new StringBuffer(s).reverse().toString();
    }
 
    // Palindrome check, ignoring case, spaces and punctuation
    static boolean isPalindrome(String s) {
        StringBuffer clean = new StringBuffer();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                clean.append(Character.toLowerCase(c));
            }
        }
        String forward = clean.toString();
        return forward.equals(clean.reverse().toString());
    }
 
    static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                count++;
            }
        }
        return count;
    }
 
    static int countWords(String s) {
        String t = s.trim();
        return t.isEmpty() ? 0 : t.split("\\s+").length;
    }
 
    // Capitalize the first letter of every word
    static String capitalize(String s) {
        StringBuffer sb = new StringBuffer(s);
        for (int i = 0; i < sb.length(); i++) {
            if (i == 0 || Character.isWhitespace(sb.charAt(i - 1))) {
                sb.setCharAt(i, Character.toUpperCase(sb.charAt(i)));
            }
        }
        return sb.toString();
    }
 
    // Keep only the first occurrence of each character
    static String removeDuplicates(String s) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            String ch = String.valueOf(s.charAt(i));
            if (sb.indexOf(ch) == -1) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
 
    // Replace every occurrence of target
    static String replaceAll(String s, String target, String value) {
        if (target.isEmpty()) {
            throw new IllegalArgumentException("Target must not be empty.");
        }
        StringBuffer sb = new StringBuffer(s);
        int index = sb.indexOf(target);
        while (index != -1) {
            sb.replace(index, index + target.length(), value);
            index = sb.indexOf(target, index + value.length());
        }
        return sb.toString();
    }
 
    // Swap uppercase and lowercase letters
    static String toggleCase(String s) {
        StringBuffer sb = new StringBuffer(s);
        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);
            sb.setCharAt(i, Character.isUpperCase(c)
                    ? Character.toLowerCase(c)
                    : Character.toUpperCase(c));
        }
        return sb.toString();
    }
 
    // Insert text at the given position
    static String insertAt(String s, int position, String value) {
        return new StringBuffer(s).insert(position, value).toString();
    }
 
    // Delete characters from start (inclusive) to end (exclusive)
    static String deleteRange(String s, int start, int end) {
        return new StringBuffer(s).delete(start, end).toString();
    }
 
    static int countChar(String s, char target) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }
}



/**Compile using: javac Main.java, then run: java Main
7. Sample Input and Output
7.1 Sample Input
The input is predefined in main(), so no keyboard input is required: "java programming is fun".
7.2 Sample Output
Original    : java programming is fun
Reversed    : nuf si gnimmargorp avaj
Capitalized : Java Programming Is Fun
Vowels      : 7
Words       : 4
Unique chars: jav progminsfu
Replaced    : java programming is powerful
Palindrome  : false
"Madam" palindrome: true
Toggle case : jAVA
Inserted    : Java is fun
Deleted     : Java fun
Count of 'a': 3
  **/
