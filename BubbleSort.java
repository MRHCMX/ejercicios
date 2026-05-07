import java.util.Arrays;

public class BubbleSort {

    // Metodo 1: Bubble Sort clasico
    public static void bubbleSortClassic(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j]   = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Metodo 2: Bubble Sort optimizado (detiene si no hubo intercambios)
    public static void bubbleSortOptimized(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp   = arr[j];
                    arr[j]     = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break; // ya esta ordenado
        }
    }

    // Metodo 3: Bubble Sort en orden descendente
    public static void bubbleSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp   = arr[j];
                    arr[j]     = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // Metodo 4: Bubble Sort para Strings
    public static void bubbleSortStrings(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareToIgnoreCase(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j]      = arr[j + 1];
                    arr[j + 1]  = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // Muestra el proceso paso a paso
    public static void bubbleSortVerbose(int[] arr) {
        int n = arr.length;
        System.out.println("  Inicial:  " + Arrays.toString(arr));
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp   = arr[j];
                    arr[j]     = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            System.out.printf("  Paso %d:   %s%n", i + 1, Arrays.toString(arr));
            if (!swapped) {
                System.out.println("  Array ya ordenado, deteniendo.");
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90};

        // Metodo 1: Clasico
        int[] arr1 = original.clone();
        bubbleSortClassic(arr1);
        System.out.println("=== Bubble Sort Clasico ===");
        System.out.println("  Original:   " + Arrays.toString(original));
        System.out.println("  Ordenado:   " + Arrays.toString(arr1));

        // Metodo 2: Optimizado
        int[] arr2 = original.clone();
        bubbleSortOptimized(arr2);
        System.out.println("\n=== Bubble Sort Optimizado ===");
        System.out.println("  Original:   " + Arrays.toString(original));
        System.out.println("  Ordenado:   " + Arrays.toString(arr2));

        // Metodo 3: Descendente
        int[] arr3 = original.clone();
        bubbleSortDescending(arr3);
        System.out.println("\n=== Bubble Sort Descendente ===");
        System.out.println("  Original:   " + Arrays.toString(original));
        System.out.println("  Ordenado:   " + Arrays.toString(arr3));

        // Metodo 4: Strings
        String[] words = {"platano", "manzana", "uva", "cereza", "kiwi"};
        System.out.println("\n=== Bubble Sort con Strings ===");
        System.out.println("  Original:   " + Arrays.toString(words));
        bubbleSortStrings(words);
        System.out.println("  Ordenado:   " + Arrays.toString(words));

        // Proceso paso a paso
        System.out.println("\n=== Proceso Paso a Paso ===");
        int[] arr4 = {5, 3, 8, 1, 4};
        bubbleSortVerbose(arr4);

        // Caso ya ordenado (ventaja del optimizado)
        System.out.println("\n=== Caso ya ordenado ===");
        int[] sorted = {1, 2, 3, 4, 5};
        bubbleSortVerbose(sorted);
    }
}
