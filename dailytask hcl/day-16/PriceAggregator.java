
import java.util.*;
import java.util.concurrent.*;

public class PriceAggregator {

    // Supplier simulation
    static double fetchPrice(String supplierName, double price, int delay)
            throws InterruptedException {

        System.out.println(supplierName + " fetching price...");

        Thread.sleep(delay);

        System.out.println(supplierName + " returned: Rs." + price);

        return price;
    }

    // 1. Sequential price fetching
    static long fetchSequentially() throws InterruptedException {

        System.out.println("\n===== SEQUENTIAL PRICE FETCHING =====");

        long startTime = System.currentTimeMillis();

        double priceA = fetchPrice("Supplier A", 500, 1000);
        double priceB = fetchPrice("Supplier B", 450, 2000);
        double priceC = fetchPrice("Supplier C", 550, 1500);

        double total = priceA + priceB + priceC;

        long executionTime = System.currentTimeMillis() - startTime;

        System.out.println("Total price: Rs." + total);
        System.out.println("Sequential time: " + executionTime + " ms");

        return executionTime;
    }

    // 2. ExecutorService + Callable + Future
    static long fetchConcurrently() throws Exception {

        System.out.println("\n===== EXECUTOR SERVICE + CALLABLE =====");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        long startTime = System.currentTimeMillis();

        try {
            Future<Double> futureA = executor.submit(
                    () -> fetchPrice("Supplier A", 500, 1000));

            Future<Double> futureB = executor.submit(
                    () -> fetchPrice("Supplier B", 450, 2000));

            Future<Double> futureC = executor.submit(
                    () -> fetchPrice("Supplier C", 550, 1500));

            // Future.get() waits for the result
            double priceA = futureA.get();
            double priceB = futureB.get();
            double priceC = futureC.get();

            double total = priceA + priceB + priceC;

            long executionTime = System.currentTimeMillis() - startTime;

            System.out.println("Total price: Rs." + total);
            System.out.println("Concurrent time: " + executionTime + " ms");

            return executionTime;

        } finally {
            executor.shutdown();
        }
    }

    // Helper method for CompletableFuture
    static CompletableFuture<Double> createPriceFuture(
            String supplierName, double price, int delay,
            ExecutorService executor) {

        return CompletableFuture.supplyAsync(() -> {
            try {
                return fetchPrice(supplierName, price, delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new CompletionException(e);
            }
        }, executor);
    }

    // 3. CompletableFuture with failure handling
    static long fetchWithCompletableFuture() {

        System.out.println("\n===== COMPLETABLE FUTURE =====");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        long startTime = System.currentTimeMillis();

        try {
            CompletableFuture<Double> futureA =
                    createPriceFuture("Supplier A", 500, 1000, executor);

            CompletableFuture<Double> futureB =
                    createPriceFuture("Supplier B", 450, 2000, executor);

            // Supplier C deliberately fails
            
            // Supplier C deliberately fails
            CompletableFuture<Double> futureC =
                    CompletableFuture.<Double>supplyAsync(() -> {
                        try {
                            System.out.println(
                                    "Supplier C fetching price...");

                            Thread.sleep(1500);

                            throw new RuntimeException(
                                    "Supplier C is unavailable!");

                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            throw new CompletionException(e);
                        }
                    }, executor).exceptionally(exception -> {

                        System.out.println("Failure handled: "
                                + exception.getMessage());

                        return 0.0;
                    });


            // thenApply: Transform a result
            CompletableFuture<Double> discountedPrice =
                    futureA.thenApply(price -> price * 0.90);

            // thenCombine: Combine two results
            CompletableFuture<Double> combinedPrice =
                    futureA.thenCombine(futureB, Double::sum);

            // allOf: Wait for all three suppliers
            CompletableFuture<Void> allSuppliers =
                    CompletableFuture.allOf(
                            futureA, futureB, futureC);

            allSuppliers.join();

            double priceA = futureA.join();
            double priceB = futureB.join();
            double priceC = futureC.join();

            double total = priceA + priceB + priceC;

            System.out.println("Supplier A price: Rs." + priceA);
            System.out.println("Supplier B price: Rs." + priceB);
            System.out.println("Supplier C price: Rs." + priceC);

            System.out.println("Total available price: Rs." + total);

            System.out.println("Supplier A after 10% discount: Rs."
                    + discountedPrice.join());

            System.out.println("Combined price of A and B: Rs."
                    + combinedPrice.join());

            long executionTime = System.currentTimeMillis() - startTime;

            System.out.println("CompletableFuture time: "
                    + executionTime + " ms");

            return executionTime;

        } finally {
            executor.shutdown();
        }
    }

    // 4. Practical application: Parallel availability check
    static void checkAvailability() {

        System.out.println("\n===== PARALLEL AVAILABILITY CHECK =====");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            CompletableFuture<Boolean> stockA =
                    CompletableFuture.supplyAsync(() -> {
                        sleep(1000);
                        System.out.println("Warehouse A checked");
                        return true;
                    }, executor);

            CompletableFuture<Boolean> stockB =
                    CompletableFuture.supplyAsync(() -> {
                        sleep(1500);
                        System.out.println("Warehouse B checked");
                        return false;
                    }, executor);

            CompletableFuture<Boolean> stockC =
                    CompletableFuture.supplyAsync(() -> {
                        sleep(1200);
                        System.out.println("Warehouse C checked");
                        return true;
                    }, executor);

            CompletableFuture.allOf(stockA, stockB, stockC).join();

            System.out.println("Warehouse A available: " + stockA.join());
            System.out.println("Warehouse B available: " + stockB.join());
            System.out.println("Warehouse C available: " + stockC.join());

            boolean available = stockA.join()
                    || stockB.join()
                    || stockC.join();

            System.out.println("Product available: " + available);

        } finally {
            executor.shutdown();
        }
    }

    // Helper method for availability simulation
    static void sleep(int delay) {
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new CompletionException(e);
        }
    }

    // 5. Main method
    public static void main(String[] args) throws Exception {

        long sequentialTime = fetchSequentially();

        long executorTime = fetchConcurrently();

        long completableFutureTime = fetchWithCompletableFuture();

        checkAvailability();

        // Timing comparison
        System.out.println("\n===== EXECUTION TIME COMPARISON =====");

        System.out.println("Sequential: "
                + sequentialTime + " ms");

        System.out.println("ExecutorService: "
                + executorTime + " ms");

        System.out.println("CompletableFuture: "
                + completableFutureTime + " ms");

        System.out.println("\n===== EXECUTION COMPLETED =====");
    }
}
