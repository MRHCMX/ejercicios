import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    // Metodo 1: Usando if/else clasico
    public static void fizzBuzzClassic(int n) {
        System.out.println("--- Metodo Clasico (if/else) ---");
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    // Metodo 2: Usando StringBuilder (evita multiples condiciones)
    public static void fizzBuzzWithStringBuilder(int n) {
        System.out.println("--- Metodo StringBuilder ---");
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            if (i % 3 == 0) sb.append("Fizz");
            if (i % 5 == 0) sb.append("Buzz");
            System.out.println(sb.length() > 0 ? sb.toString() : i);
        }
    }

    // Metodo 3: Retorna una lista con los resultados
    public static List<String> fizzBuzzToList(int n) {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0)      result.add("FizzBuzz");
            else if (i % 3 == 0)  result.add("Fizz");
            else if (i % 5 == 0)  result.add("Buzz");
            else                   result.add(String.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        int limit = 20;

        fizzBuzzClassic(limit);
        System.out.println();

        fizzBuzzWithStringBuilder(limit);
        System.out.println();

        System.out.println("--- Metodo Lista ---");
        List<String> results = fizzBuzzToList(limit);
        System.out.println(results);
    }
}
