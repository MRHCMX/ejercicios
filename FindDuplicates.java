import java.util.*;
import java.util.stream.Collectors;

public class FindDuplicates {

    // Metodo 1: Usando HashSet
    public static List<Integer> findWithHashSet(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        return new ArrayList<>(duplicates);
    }

    // Metodo 2: Usando HashMap para contar frecuencias
    public static Map<Integer, Integer> findWithFrequency(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        return frequency.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    // Metodo 3: Usando ordenamiento (sin estructuras extra)
    public static List<Integer> findWithSorting(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        List<Integer> duplicates = new ArrayList<>();
        for (int i = 0; i < sorted.length - 1; i++) {
            if (sorted[i] == sorted[i + 1] && !duplicates.contains(sorted[i])) {
                duplicates.add(sorted[i]);
            }
        }

        return duplicates;
    }

    // Metodo 4: Usando Streams
    public static List<Integer> findWithStreams(int[] arr) {
        Map<Integer, Long> frequency = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()));

        return frequency.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 2, 3, 5, 7, 5, 5, 8};

        System.out.println("Array original: " + Arrays.toString(arr));
        System.out.println();

        // Metodo 1
        List<Integer> hashSetResult = findWithHashSet(arr);
        Collections.sort(hashSetResult);
        System.out.println("HashSet:        " + hashSetResult);

        // Metodo 2
        Map<Integer, Integer> freqResult = findWithFrequency(arr);
        System.out.println("Frecuencias:    " + new TreeMap<>(freqResult));

        // Metodo 3
        List<Integer> sortResult = findWithSorting(arr);
        System.out.println("Ordenamiento:   " + sortResult);

        // Metodo 4
        List<Integer> streamResult = findWithStreams(arr);
        Collections.sort(streamResult);
        System.out.println("Streams:        " + streamResult);

        // Caso con strings
        System.out.println("\n--- Con Strings ---");
        String[] words = {"manzana", "pera", "manzana", "uva", "pera", "manzana"};
        System.out.println("Array original: " + Arrays.toString(words));

        Map<String, Long> wordFreq = Arrays.stream(words)
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        wordFreq.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println("  \"" + e.getKey() + "\" aparece " + e.getValue() + " veces"));
    }
}
