import java.util.Arrays;

public class BinarySearch {

    // Metodo 1: Iterativo
    public static int searchIterative(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target)   return mid;
            else if (arr[mid] < target) left = mid + 1;
            else                        right = mid - 1;
        }

        return -1;
    }

    // Metodo 2: Recursivo
    public static int searchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) return -1;

        int mid = left + (right - left) / 2;

        if (arr[mid] == target)    return mid;
        if (arr[mid] < target)     return searchRecursive(arr, target, mid + 1, right);
        return                            searchRecursive(arr, target, left, mid - 1);
    }

    // Metodo 3: Usando Arrays.binarySearch de Java
    public static int searchBuiltIn(int[] arr, int target) {
        return Arrays.binarySearch(arr, target);
    }

    // Metodo 4: Encontrar el primer elemento >= target (lower bound)
    public static int lowerBound(int[] arr, int target) {
        int left = 0, right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) left = mid + 1;
            else                   right = mid;
        }

        return left;
    }

    // Metodo 5: Encontrar el ultimo elemento <= target (upper bound)
    public static int upperBound(int[] arr, int target) {
        int left = 0, right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= target) left = mid + 1;
            else                    right = mid;
        }

        return left - 1;
    }

    // Metodo 6: Busqueda en matriz ordenada (2D)
    public static int[] searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0, right = rows * cols - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = matrix[mid / cols][mid % cols];

            if (value == target)      return new int[]{mid / cols, mid % cols};
            else if (value < target)  left = mid + 1;
            else                      right = mid - 1;
        }

        return new int[]{-1, -1};
    }

    // Muestra el proceso paso a paso
    public static void searchVerbose(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int paso = 1;

        System.out.println("  Buscando " + target + " en " + Arrays.toString(arr));
        while (left <= right) {
            int mid = left + (right - left) / 2;
            System.out.printf("  Paso %d: left=%d mid=%d right=%d | arr[mid]=%d%n",
                    paso++, left, mid, right, arr[mid]);

            if (arr[mid] == target) {
                System.out.println("  Encontrado en indice " + mid);
                return;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("  No encontrado");
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38, 45, 67, 89};

        System.out.println("=== Binary Search ===");
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println();

        // Comparacion de metodos
        int[] targets = {23, 89, 2, 50};
        System.out.printf("%-8s %-12s %-12s %-12s%n", "Target", "Iterativo", "Recursivo", "BuiltIn");
        System.out.println("-".repeat(46));

        for (int target : targets) {
            int iter = searchIterative(arr, target);
            int rec  = searchRecursive(arr, target, 0, arr.length - 1);
            int blt  = searchBuiltIn(arr, target);
            System.out.printf("%-8d %-12s %-12s %-12s%n",
                target,
                iter  == -1 ? "No encontrado" : "indice " + iter,
                rec   == -1 ? "No encontrado" : "indice " + rec,
                blt   <  0  ? "No encontrado" : "indice " + blt
            );
        }

        // Lower y upper bound
        int[] arrDups = {1, 3, 3, 3, 5, 7, 9};
        System.out.println("\n=== Lower / Upper Bound ===");
        System.out.println("Array: " + Arrays.toString(arrDups));
        System.out.println("Buscando 3:");
        System.out.println("  Lower bound (primer indice >= 3): " + lowerBound(arrDups, 3));
        System.out.println("  Upper bound (ultimo indice <= 3): " + upperBound(arrDups, 3));

        // Busqueda en matriz 2D
        int[][] matrix = {
            { 1,  4,  7, 11},
            {15, 19, 22, 30},
            {36, 40, 55, 68},
            {70, 85, 91, 99}
        };
        System.out.println("\n=== Busqueda en Matriz 2D ===");
        System.out.println("Matriz:");
        for (int[] row : matrix) System.out.println("  " + Arrays.toString(row));
        int[] pos1 = searchMatrix(matrix, 55);
        int[] pos2 = searchMatrix(matrix, 42);
        System.out.println("Buscando 55: fila=" + pos1[0] + " col=" + pos1[1]);
        System.out.println("Buscando 42: " + (pos2[0] == -1 ? "No encontrado" : pos2));

        // Proceso paso a paso
        System.out.println("\n=== Proceso Paso a Paso ===");
        searchVerbose(arr, 23);
        System.out.println();
        searchVerbose(arr, 50);
    }
}
