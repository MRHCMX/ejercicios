import java.util.*;
import java.util.stream.Collectors;

public class Anagram {

    // Metodo 1: Ordenando caracteres
    public static boolean isAnagramBySorting(String s1, String s2) {
        String clean1 = s1.toLowerCase().replaceAll("[^a-z]", "");
        String clean2 = s2.toLowerCase().replaceAll("[^a-z]", "");

        if (clean1.length() != clean2.length()) return false;

        char[] arr1 = clean1.toCharArray();
        char[] arr2 = clean2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    // Metodo 2: Usando HashMap para contar frecuencias
    public static boolean isAnagramByFrequency(String s1, String s2) {
        String clean1 = s1.toLowerCase().replaceAll("[^a-z]", "");
        String clean2 = s2.toLowerCase().replaceAll("[^a-z]", "");

        if (clean1.length() != clean2.length()) return false;

        Map<Character, Integer> frequency = new HashMap<>();

        for (char c : clean1.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        for (char c : clean2.toCharArray()) {
            if (!frequency.containsKey(c)) return false;
            frequency.put(c, frequency.get(c) - 1);
            if (frequency.get(c) < 0) return false;
        }

        return true;
    }

    // Metodo 3: Usando arreglo de 26 posiciones (solo letras a-z)
    public static boolean isAnagramByArray(String s1, String s2) {
        String clean1 = s1.toLowerCase().replaceAll("[^a-z]", "");
        String clean2 = s2.toLowerCase().replaceAll("[^a-z]", "");

        if (clean1.length() != clean2.length()) return false;

        int[] count = new int[26];

        for (char c : clean1.toCharArray()) count[c - 'a']++;
        for (char c : clean2.toCharArray()) count[c - 'a']--;

        for (int n : count) {
            if (n != 0) return false;
        }

        return true;
    }

    // Metodo 4: Agrupar una lista de palabras en grupos de anagramas
    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        return words.stream().collect(Collectors.groupingBy(word -> {
            char[] chars = word.toLowerCase().toCharArray();
            Arrays.sort(chars);
            return new String(chars);
        }));
    }

    public static void main(String[] args) {
        // Pares de palabras a evaluar
        String[][] pairs = {
            {"listen",  "silent"},
            {"triangle", "integral"},
            {"hello",   "world"},
            {"Amor",    "Roma"},
            {"Astro",   "Taros"},
            {"Java",    "Vaja"},
            {"1010",    "0011"}
        };

        System.out.println("=== Verificacion de Anagramas ===\n");
        System.out.printf("%-15s %-15s %-12s %-12s %-12s%n",
                "Palabra 1", "Palabra 2", "Sorting", "Frequency", "Array");
        System.out.println("-".repeat(67));

        for (String[] pair : pairs) {
            System.out.printf("%-15s %-15s %-12s %-12s %-12s%n",
                pair[0], pair[1],
                isAnagramBySorting(pair[0], pair[1]),
                isAnagramByFrequency(pair[0], pair[1]),
                isAnagramByArray(pair[0], pair[1])
            );
        }

        // Agrupar lista de palabras en grupos de anagramas
        System.out.println("\n=== Agrupacion de Anagramas ===\n");
        List<String> words = Arrays.asList(
            "eat", "tea", "tan", "ate", "nat", "bat",
            "listen", "silent", "enlist", "inlets"
        );

        System.out.println("Palabras: " + words);
        System.out.println();

        Map<String, List<String>> groups = groupAnagrams(words);
        int groupNum = 1;
        for (List<String> group : groups.values()) {
            System.out.println("Grupo " + groupNum++ + ": " + group);
        }
    }
}
