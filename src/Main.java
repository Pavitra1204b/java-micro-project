import java.util.Scanner;
import java.util.Arrays;

class StringOperations {

    // 1. Reverse a string
    public static String reverse(String str) {
        StringBuffer sb = new StringBuffer(str);
        return sb.reverse().toString();
    }

    // 2. Remove duplicate characters
    public static String removeDuplicates(String str) {
        StringBuffer result = new StringBuffer();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
            }
        }

        return result.toString();
    }

    // 3. Check whether two strings are anagrams
    public static boolean isAnagram(String s1, String s2) {

        s1 = s1.toLowerCase().replaceAll("\\s+", "");
        s2 = s2.toLowerCase().replaceAll("\\s+", "");

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }

    // 4. Toggle uppercase and lowercase
    public static String toggleCase(String str) {

        StringBuffer result = new StringBuffer();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isUpperCase(ch)) {
                result.append(Character.toLowerCase(ch));
            }
            else if (Character.isLowerCase(ch)) {
                result.append(Character.toUpperCase(ch));
            }
            else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STRING TOOLKIT =====");
            System.out.println("1. Reverse String");
            System.out.println("2. Remove Duplicate Characters");
            System.out.println("3. Check Anagram");
            System.out.println("4. Toggle Case");
            System.out.println("5. String vs StringBuffer");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter a string: ");
                    String str1 = sc.nextLine();

                    System.out.println("Reversed String: "
                            + StringOperations.reverse(str1));
                    break;

                case 2:
                    System.out.print("Enter a string: ");
                    String str2 = sc.nextLine();

                    System.out.println("After removing duplicates: "
                            + StringOperations.removeDuplicates(str2));
                    break;

                case 3:
                    System.out.print("Enter first string: ");
                    String s1 = sc.nextLine();

                    System.out.print("Enter second string: ");
                    String s2 = sc.nextLine();

                    if (StringOperations.isAnagram(s1, s2)) {
                        System.out.println("Both strings are anagrams.");
                    } else {
                        System.out.println("Strings are not anagrams.");
                    }
                    break;

                case 4:
                    System.out.print("Enter a string: ");
                    String str4 = sc.nextLine();

                    System.out.println("Toggled String: "
                            + StringOperations.toggleCase(str4));
                    break;

                case 5:
                    String text = "Hello";
                    StringBuffer buffer =
                            new StringBuffer("Hello");

                    text.concat(" World");
                    buffer.append(" World");

                    System.out.println("String: " + text);
                    System.out.println("StringBuffer: " + buffer);
                    break;

                case 0:
                    System.out.println("Thank you for using String Toolkit!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
