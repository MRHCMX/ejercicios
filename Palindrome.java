public class Palindrome {

    // Metodo 1: Usando StringBuilder
    public static boolean isPalindromeWithStringBuilder(String str) {
        String cleaned = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    // Metodo 2: Usando dos punteros (two pointers)
    public static boolean isPalindromeWithTwoPointers(String str) {
        String cleaned = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0, right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    // Metodo 3: Usando recursion
    public static boolean isPalindromeWithRecursion(String str) {
        String cleaned = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        return checkPalindrome(cleaned, 0, cleaned.length() - 1);
    }

    private static boolean checkPalindrome(String str, int left, int right) {
        if (left >= right) return true;
        if (str.charAt(left) != str.charAt(right)) return false;
        return checkPalindrome(str, left + 1, right - 1);
    }

    public static void main(String[] args) {
        String[] testCases = {
            "racecar",
            "Hola",
            "A man a plan a canal Panama",
            "anita lava la tina",
            "Java"
        };

        System.out.println("=== Verificacion de Palindromos ===\n");
        System.out.printf("%-30s %-15s %-15s %-15s%n", "Texto", "StringBuilder", "TwoPointers", "Recursion");
        System.out.println("-".repeat(78));

        for (String test : testCases) {
            System.out.printf("%-30s %-15s %-15s %-15s%n",
                test,
                isPalindromeWithStringBuilder(test),
                isPalindromeWithTwoPointers(test),
                isPalindromeWithRecursion(test)
            );
        }
    }
}
