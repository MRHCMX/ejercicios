import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class ConcurrentProcessing {

    // Metodo 1: Thread basico
    static class TareaThread extends Thread {
        private final String nombre;
        private final int duracion;

        TareaThread(String nombre, int duracion) {
            this.nombre = nombre;
            this.duracion = duracion;
        }

        @Override
        public void run() {
            System.out.println("  [Thread] Iniciando: " + nombre);
            try {
                Thread.sleep(duracion);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("  [Thread] Completado: " + nombre + " (" + duracion + "ms)");
        }
    }

    // Metodo 2: Runnable con ExecutorService
    static void procesarConExecutor(List<String> tareas) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (String tarea : tareas) {
            executor.submit(() -> {
                System.out.println("  [Executor] Procesando: " + tarea
                        + " | Hilo: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }

    // Metodo 3: Callable + Future (retorna resultado)
    static List<Integer> procesarConFuture(List<Integer> numeros) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<Integer>> futures = new ArrayList<>();

        for (int num : numeros) {
            futures.add(executor.submit(() -> {
                Thread.sleep(50);
                return num * num; // calcula el cuadrado
            }));
        }

        List<Integer> resultados = new ArrayList<>();
        for (Future<Integer> future : futures) {
            resultados.add(future.get());
        }

        executor.shutdown();
        return resultados;
    }

    // Metodo 4: CompletableFuture (encadenamiento de tareas)
    static CompletableFuture<String> procesarConCompletableFuture(String dato) {
        return CompletableFuture
                .supplyAsync(() -> {
                    System.out.println("  [CF] Paso 1 - Obteniendo dato: " + dato);
                    return dato.toUpperCase();
                })
                .thenApply(resultado -> {
                    System.out.println("  [CF] Paso 2 - Transformando: " + resultado);
                    return "Procesado: " + resultado;
                })
                .thenApply(resultado -> {
                    System.out.println("  [CF] Paso 3 - Finalizando");
                    return resultado + " ✓";
                });
    }

    // Metodo 5: Contador compartido con AtomicInteger (thread-safe)
    static void contadorConcurrente() throws InterruptedException {
        AtomicInteger contador = new AtomicInteger(0);
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 100; i++) {
            executor.submit(contador::incrementAndGet);
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("  Contador final (esperado 100): " + contador.get());
    }

    // Metodo 6: Parallel Streams
    static long procesarConParallelStream(List<Integer> numeros) {
        return numeros.parallelStream()
                .filter(n -> n % 2 == 0)
                .mapToLong(n -> (long) n * n)
                .sum();
    }

    public static void main(String[] args) throws Exception {

        // Metodo 1: Threads basicos
        System.out.println("=== 1. Threads Basicos ===");
        Thread t1 = new TareaThread("Tarea-A", 300);
        Thread t2 = new TareaThread("Tarea-B", 150);
        Thread t3 = new TareaThread("Tarea-C", 200);
        t1.start(); t2.start(); t3.start();
        t1.join();  t2.join();  t3.join();

        // Metodo 2: ExecutorService
        System.out.println("\n=== 2. ExecutorService (pool de 3 hilos) ===");
        List<String> tareas = Arrays.asList("Tarea-1", "Tarea-2", "Tarea-3", "Tarea-4", "Tarea-5");
        procesarConExecutor(tareas);

        // Metodo 3: Callable + Future
        System.out.println("\n=== 3. Callable + Future (cuadrados) ===");
        List<Integer> numeros = Arrays.asList(2, 3, 4, 5, 6);
        List<Integer> cuadrados = procesarConFuture(numeros);
        System.out.println("  Entrada:    " + numeros);
        System.out.println("  Cuadrados:  " + cuadrados);

        // Metodo 4: CompletableFuture
        System.out.println("\n=== 4. CompletableFuture (encadenado) ===");
        String resultado = procesarConCompletableFuture("hola mundo").get();
        System.out.println("  Resultado: " + resultado);

        // Metodo 5: AtomicInteger
        System.out.println("\n=== 5. AtomicInteger (contador thread-safe) ===");
        contadorConcurrente();

        // Metodo 6: Parallel Stream
        System.out.println("\n=== 6. Parallel Stream ===");
        List<Integer> lista = new ArrayList<>(IntStream.rangeClosed(1, 10).boxed().toList());
        long suma = procesarConParallelStream(lista);
        System.out.println("  Lista: " + lista);
        System.out.println("  Suma de cuadrados de numeros pares (2²+4²+6²+8²+10²): " + suma);
    }
}
