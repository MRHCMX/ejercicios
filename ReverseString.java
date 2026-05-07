public class ReverseString {

    // Metodo 1: Usando StringBuilder
    public static String reverseWithStringBuilder(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    // Metodo 2: Usando un bucle
    public static String reverseWithLoop(String str) {
        char[] chars = str.toCharArray();
        int left = 0, right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }

    // Metodo 3: Usando recursion
    public static String reverseWithRecursion(String str) {
        if (str.isEmpty()) return str;
        return reverseWithRecursion(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        String original = "Hola Mundo";

        System.out.println("Original:          " + original);
        System.out.println("StringBuilder:     " + reverseWithStringBuilder(original));
        System.out.println("Bucle (swap):      " + reverseWithLoop(original));
        System.out.println("Recursion:         " + reverseWithRecursion(original));
    }
}
