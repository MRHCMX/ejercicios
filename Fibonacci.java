import java.util.HashMap;
import java.util.Map;

public class Fibonacci {

    // Metodo 1: Recursion simple (ineficiente)
    public static long fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    // Metodo 2: Memoization (recursion optimizada con cache)
    private static Map<Integer, Long> cache = new HashMap<>();

    public static long fibMemoization(int n) {
        if (n <= 1) return n;
        if (cache.containsKey(n)) return cache.get(n);
        long result = fibMemoization(n - 1) + fibMemoization(n - 2);
        cache.put(n, result);
        return result;
    }

    // Metodo 3: Iterativo (mas eficiente)
    public static long fibIterative(int n) {
        if (n <= 1) return n;
        long prev = 0, curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    // Metodo 4: Imprime la secuencia completa hasta n
    public static void printSequence(int n) {
        System.out.print("Secuencia: ");
        long prev = 0, curr = 1;
        System.out.print(prev + " " + curr);
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
            System.out.print(" " + curr);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 10;

        System.out.println("=== Fibonacci hasta n=" + n + " ===\n");

        // Comparacion de resultados
        System.out.printf("%-5s %-15s %-15s %-15s%n", "n", "Recursivo", "Memoization", "Iterativo");
        System.out.println("-".repeat(52));

        for (int i = 0; i <= n; i++) {
            System.out.printf("%-5d %-15d %-15d %-15d%n",
                i,
                fibRecursive(i),
                fibMemoization(i),
                fibIterative(i)
            );
        }

        System.out.println();
        printSequence(n);

        // Comparacion de rendimiento
        System.out.println("\n=== Comparacion de rendimiento (n=40) ===");

        long start = System.currentTimeMillis();
        fibRecursive(40);
        System.out.println("Recursivo:   " + (System.currentTimeMillis() - start) + " ms");

        cache.clear();
        start = System.currentTimeMillis();
        fibMemoization(40);
        System.out.println("Memoization: " + (System.currentTimeMillis() - start) + " ms");

        start = System.currentTimeMillis();
        fibIterative(40);
        System.out.println("Iterativo:   " + (System.currentTimeMillis() - start) + " ms");
    }
}
