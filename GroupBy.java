import java.util.*;
import java.util.stream.Collectors;

public class GroupBy {

    // Clase modelo
    static class Empleado {
        String nombre;
        String departamento;
        String ciudad;
        double salario;

        Empleado(String nombre, String departamento, String ciudad, double salario) {
            this.nombre = nombre;
            this.departamento = departamento;
            this.ciudad = ciudad;
            this.salario = salario;
        }

        @Override
        public String toString() {
            return nombre + " ($" + salario + ")";
        }
    }

    // Metodo 1: Group By manual con HashMap
    public static Map<String, List<Empleado>> groupByManual(List<Empleado> empleados, String campo) {
        Map<String, List<Empleado>> grupos = new HashMap<>();

        for (Empleado e : empleados) {
            String clave = campo.equals("departamento") ? e.departamento : e.ciudad;
            grupos.computeIfAbsent(clave, k -> new ArrayList<>()).add(e);
        }

        return grupos;
    }

    // Metodo 2: Group By con Streams
    public static Map<String, List<Empleado>> groupByDepartamento(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(e -> e.departamento));
    }

    // Metodo 3: Group By con conteo
    public static Map<String, Long> groupByConteo(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(e -> e.departamento, Collectors.counting()));
    }

    // Metodo 4: Group By con salario promedio
    public static Map<String, Double> groupBySalarioPromedio(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(
                        e -> e.departamento,
                        Collectors.averagingDouble(e -> e.salario)
                ));
    }

    // Metodo 5: Group By con salario total
    public static Map<String, Double> groupBySalarioTotal(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(
                        e -> e.departamento,
                        Collectors.summingDouble(e -> e.salario)
                ));
    }

    // Metodo 6: Group By multiple campos (departamento + ciudad)
    public static Map<String, Map<String, List<Empleado>>> groupByMultiple(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(
                        e -> e.departamento,
                        Collectors.groupingBy(e -> e.ciudad)
                ));
    }

    public static void main(String[] args) {
        List<Empleado> empleados = Arrays.asList(
            new Empleado("Ana",     "IT",      "CDMX",       75000),
            new Empleado("Carlos",  "IT",      "Monterrey",  80000),
            new Empleado("Maria",   "RRHH",    "CDMX",       60000),
            new Empleado("Luis",    "RRHH",    "Guadalajara",65000),
            new Empleado("Sofia",   "Ventas",  "CDMX",       55000),
            new Empleado("Pedro",   "Ventas",  "Monterrey",  58000),
            new Empleado("Laura",   "IT",      "CDMX",       90000),
            new Empleado("Jorge",   "Ventas",  "Guadalajara",52000)
        );

        // Metodo 1: Manual
        System.out.println("=== 1. Group By Manual (por departamento) ===");
        Map<String, List<Empleado>> manual = groupByManual(empleados, "departamento");
        new TreeMap<>(manual).forEach((depto, lista) ->
            System.out.println("  " + depto + ": " + lista));

        // Metodo 2: Streams
        System.out.println("\n=== 2. Group By Streams (por departamento) ===");
        Map<String, List<Empleado>> porDepto = groupByDepartamento(empleados);
        new TreeMap<>(porDepto).forEach((depto, lista) ->
            System.out.println("  " + depto + ": " + lista));

        // Metodo 3: Conteo
        System.out.println("\n=== 3. Conteo por departamento ===");
        Map<String, Long> conteo = groupByConteo(empleados);
        new TreeMap<>(conteo).forEach((depto, count) ->
            System.out.println("  " + depto + ": " + count + " empleados"));

        // Metodo 4: Salario promedio
        System.out.println("\n=== 4. Salario promedio por departamento ===");
        Map<String, Double> promedio = groupBySalarioPromedio(empleados);
        new TreeMap<>(promedio).forEach((depto, avg) ->
            System.out.printf("  %-10s $%.2f%n", depto + ":", avg));

        // Metodo 5: Salario total
        System.out.println("\n=== 5. Salario total por departamento ===");
        Map<String, Double> total = groupBySalarioTotal(empleados);
        new TreeMap<>(total).forEach((depto, sum) ->
            System.out.printf("  %-10s $%.2f%n", depto + ":", sum));

        // Metodo 6: Agrupacion multiple
        System.out.println("\n=== 6. Group By multiple (departamento -> ciudad) ===");
        Map<String, Map<String, List<Empleado>>> multiple = groupByMultiple(empleados);
        new TreeMap<>(multiple).forEach((depto, ciudades) -> {
            System.out.println("  " + depto + ":");
            new TreeMap<>(ciudades).forEach((ciudad, lista) ->
                System.out.println("    " + ciudad + ": " + lista));
        });
    }
}
