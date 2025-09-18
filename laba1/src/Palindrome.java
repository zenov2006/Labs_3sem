public class Palindrome {

    public static String reverseString(String s) {
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return reversed;
    }
    public static boolean isPalindrome(String s) {
        return s.equals(reverseString(s));
    }
    public static void main(String[] args) {
        String[] testStrings = {"шалаш", "привет", "топот", "мир"};
        for (String s : testStrings) {
            if (isPalindrome(s)) {
                System.out.println(s + " - палиндром");
            } else {
                System.out.println(s + " - не палиндром");
            }
        }
        if (args.length > 0) {
            System.out.println("\nПроверка аргументов командной строки:");
            for (String s : args) {
                if (isPalindrome(s)) {
                    System.out.println(s + " - палиндром");
                } else {
                    System.out.println(s + " - не палиндром");
                }
            }
        } else {
            System.out.println("\nАргументы командной строки не переданы.");
        }
    }
}